package com.analytics.dota.service.processing.upload;

import com.analytics.dota.db.model.Event;
import com.analytics.dota.db.model.ProTeam;
import com.analytics.dota.db.model.ProTeamOfficialMatch;
import com.analytics.dota.mapper.ModelMapper;
import com.analytics.dota.model.ProcessingDataType;
import com.analytics.dota.model.opendota.MatchInfo;
import com.analytics.dota.model.opendota.PickBansInfo;
import com.analytics.dota.model.opendota.ProMatchInfo;
import com.analytics.dota.model.opendota.type.DotaSideType;
import com.analytics.dota.service.*;
import com.analytics.dota.service.opendota.OpenDotaClientService;
import com.analytics.dota.service.processing.OpenDotaDataProcessing;
import jakarta.validation.constraints.NotNull;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.time.LocalTime;
import java.time.temporal.ChronoUnit;
import java.util.Comparator;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
@Slf4j
public class ProMatchesProcessingService extends OpenDotaDataProcessing {

    private final static Integer STAT_PERIOD_DAYS = 7;

    private final HeroService heroService;
    private final ProTeamService proTeamService;
    private final EventService eventService;
    private final ProTeamOfficialMatchService proTeamOfficialMatchService;

    public ProMatchesProcessingService(OpenDotaClientService openDotaClientService, ModelMapper mapper,
                                       HeroService heroService, ProTeamService proTeamService, EventService eventService,
                                       ProTeamOfficialMatchService proTeamOfficialMatchService) {
        super(openDotaClientService, mapper);
        this.heroService = heroService;
        this.proTeamService = proTeamService;
        this.eventService = eventService;
        this.proTeamOfficialMatchService = proTeamOfficialMatchService;
    }

    @Override
    public ProcessingDataType getType() {
        return ProcessingDataType.PRO_TEAM_OFFICIAL_MATCH;
    }

    @Override
    public void execute() {
        Long minMatchId = proTeamOfficialMatchService.findMinMatchId().orElse(null);
        if (minMatchId == null) {
            List<ProMatchInfo> proMatches = openDotaClientService.getProMatchesInfo();
            processProMatchInfoList(proMatches);
            minMatchId = proMatches.stream().map(ProMatchInfo::getMatchId).min(Long::compareTo).get();
        }
        Instant minMatchDate;
        Instant nowDate = Instant.now();
        do {
            List<ProMatchInfo> proMatches = openDotaClientService.getProMatchesInfoLessThanMatchId(minMatchId);
            minMatchDate = proMatches.stream().map(ProMatchInfo::getStartTime).min(Instant::compareTo).get();
            processProMatchInfoList(proMatches);

        } while (minMatchDate.isAfter(nowDate.minus(STAT_PERIOD_DAYS, ChronoUnit.DAYS)));
    }


    private void processProMatchInfoList(List<ProMatchInfo> proMatchInfoList) {
        proMatchInfoList.stream()
                .map(data -> mapProMatchInfoToProTeamOfficialMatch(data))
                .filter(Optional::isPresent)
                .map(Optional::get)
                .forEach(data -> {
                    Optional<ProTeamOfficialMatch> founded = proTeamOfficialMatchService.findByMatchId(data.getMatchId());
                    if (founded.isEmpty()) {
                        proTeamOfficialMatchService.create(data);
                    }
                });
    }

    private Optional<ProTeamOfficialMatch> mapProMatchInfoToProTeamOfficialMatch(ProMatchInfo data) {
        ProTeamOfficialMatch result = mapper.proMatchInfoToProTeamOfficialMatch(data);
        if (Objects.isNull(data.getMatchId())) {
            log.error("ProMatchesProcessingService:mapProMatchInfoToProTeamOfficialMatch can't define match id");
            return Optional.empty();
        }
        if (Objects.isNull(data.getDireTeamId())) {
            log.error("ProMatchesProcessingService:mapProMatchInfoToProTeamOfficialMatch can't define dire team for match id {}", data.getMatchId());
            return Optional.empty();
        }
        ProTeam direTeamId = proTeamService.findByTeamId(data.getDireTeamId()).
                orElseGet(() -> openDotaClientService.getProTeam(data.getDireTeamId()));
        if (Objects.isNull(data.getRadiantTeamId())) {
            log.error("ProMatchesProcessingService:mapProMatchInfoToProTeamOfficialMatch can't define radiant team for match id {}", data.getMatchId());
            return Optional.empty();
        }
        ProTeam radiantTeamId = proTeamService.findByTeamId(data.getRadiantTeamId())
                .orElseGet(() -> openDotaClientService.getProTeam(data.getRadiantTeamId()));
        result.setDireTeamId(direTeamId.getId());
        result.setRadiantTeamId(radiantTeamId.getId());
        MatchInfo matchInfoById = openDotaClientService.getMatchInfoById(data.getMatchId());
        if (Objects.isNull(matchInfoById)) {
            log.error("ProMatchesProcessingService:mapProMatchInfoToProTeamOfficialMatch can't define match info for match id {}", data.getMatchId());
            return Optional.empty();
        }
        if (Objects.isNull(matchInfoById.getPicksBans())) {
            log.error("ProMatchesProcessingService:mapProMatchInfoToProTeamOfficialMatch can't define pick/bans for match id {}", data.getMatchId());
            return Optional.empty();
        }
        fillPickBans(matchInfoById.getPicksBans(), result);
        Event event = eventService.findByEventId(matchInfoById.getLeagueId())
                .orElseGet(() -> eventService.create(mapper.leagueInfoToEvent(matchInfoById.getLeague())));
        result.setEventId(event.getId());
        result.setFirstBloodTime(LocalTime.ofSecondOfDay(matchInfoById.getFirstBloodTime()));
        result.setLobbyType(matchInfoById.getLobbyType());
        return Optional.ofNullable(result);

    }

    private void fillPickBans(@NotNull List<PickBansInfo> sourcePickBansInfo, @NotNull ProTeamOfficialMatch proTeamOfficialMatch) {
        List<PickBansInfo> filteredPicksBansInfo = sourcePickBansInfo.stream()
                .filter(pickBan -> !pickBan.getIsPick() && pickBan.getTeam() == DotaSideType.RADIANT.getSideNumber())
                .sorted(Comparator.comparing(PickBansInfo::getOrder))
                .collect(Collectors.toList());
        fillRadiantBans(filteredPicksBansInfo, proTeamOfficialMatch);
        filteredPicksBansInfo = sourcePickBansInfo.stream()
                .filter(pickBan -> pickBan.getIsPick() && pickBan.getTeam() == DotaSideType.RADIANT.getSideNumber())
                .sorted(Comparator.comparing(PickBansInfo::getOrder))
                .collect(Collectors.toList());
        fillRadiantPicks(filteredPicksBansInfo, proTeamOfficialMatch);
        filteredPicksBansInfo = sourcePickBansInfo.stream()
                .filter(pickBan -> !pickBan.getIsPick() && pickBan.getTeam() == DotaSideType.DIRE.getSideNumber())
                .sorted(Comparator.comparing(PickBansInfo::getOrder))
                .collect(Collectors.toList());
        fillDireBans(filteredPicksBansInfo, proTeamOfficialMatch);
        filteredPicksBansInfo = sourcePickBansInfo.stream()
                .filter(pickBan -> pickBan.getIsPick() && pickBan.getTeam() == DotaSideType.DIRE.getSideNumber())
                .sorted(Comparator.comparing(PickBansInfo::getOrder))
                .collect(Collectors.toList());
        fillDirePicks(filteredPicksBansInfo, proTeamOfficialMatch);
    }

    private void fillRadiantPicks(@NotNull List<PickBansInfo> pickBansInfo, @NotNull ProTeamOfficialMatch proTeamOfficialMatch) {
        if (pickBansInfo.size() < 5) {
            log.error("ProMatchesProcessingService:fillRadiantPicks can't define all radiant picks for match id {}", proTeamOfficialMatch.getMatchId());
        }
        if (pickBansInfo.size() >= 1) {
            proTeamOfficialMatch.setRadiantFirstPickHeroId(heroService.findByHeroId(pickBansInfo.get(0).getHeroId()).get().getId());
        }
        if (pickBansInfo.size() >= 2) {
            proTeamOfficialMatch.setRadiantSecondPickHeroId(heroService.findByHeroId(pickBansInfo.get(1).getHeroId()).get().getId());
        }
        if (pickBansInfo.size() >= 3) {
            proTeamOfficialMatch.setRadiantThirdPickHeroId(heroService.findByHeroId(pickBansInfo.get(2).getHeroId()).get().getId());
        }
        if (pickBansInfo.size() >= 4) {
            proTeamOfficialMatch.setRadiantFourthPickHeroId(heroService.findByHeroId(pickBansInfo.get(3).getHeroId()).get().getId());
        }
        if (pickBansInfo.size() >= 5) {
            proTeamOfficialMatch.setRadiantFifthPickHeroId(heroService.findByHeroId(pickBansInfo.get(4).getHeroId()).get().getId());
        }
    }

    private void fillRadiantBans(@NotNull List<PickBansInfo> pickBansInfo, @NotNull ProTeamOfficialMatch proTeamOfficialMatch) {
        if (pickBansInfo.size() < 7) {
            log.error("ProMatchesProcessingService:fillRadiantBans can't define all radiant bans for match id {}", proTeamOfficialMatch.getMatchId());
        }
        if (pickBansInfo.size() >= 1) {
            proTeamOfficialMatch.setRadiantFirstBanHeroId(heroService.findByHeroId(pickBansInfo.get(0).getHeroId()).get().getId());
        }
        if (pickBansInfo.size() >= 2) {
            proTeamOfficialMatch.setRadiantSecondBanHeroId(heroService.findByHeroId(pickBansInfo.get(1).getHeroId()).get().getId());
        }
        if (pickBansInfo.size() >= 3) {
            proTeamOfficialMatch.setRadiantThirdBanHeroId(heroService.findByHeroId(pickBansInfo.get(2).getHeroId()).get().getId());
        }
        if (pickBansInfo.size() >= 4) {
            proTeamOfficialMatch.setRadiantFourthBanHeroId(heroService.findByHeroId(pickBansInfo.get(3).getHeroId()).get().getId());
        }
        if (pickBansInfo.size() >= 5) {
            proTeamOfficialMatch.setRadiantFifthBanHeroId(heroService.findByHeroId(pickBansInfo.get(4).getHeroId()).get().getId());
        }
        if (pickBansInfo.size() >= 6) {
            proTeamOfficialMatch.setRadiantSixthBanHeroId(heroService.findByHeroId(pickBansInfo.get(5).getHeroId()).get().getId());
        }
        if (pickBansInfo.size() >= 7) {
            proTeamOfficialMatch.setRadiantSeventhBanHeroId(heroService.findByHeroId(pickBansInfo.get(6).getHeroId()).get().getId());
        }
    }

    private void fillDirePicks(@NotNull List<PickBansInfo> pickBansInfo, @NotNull ProTeamOfficialMatch proTeamOfficialMatch) {
        if (pickBansInfo.size() < 5) {
            log.error("ProMatchesProcessingService:fillDirePicks can't define all dire picks for match id {}", proTeamOfficialMatch.getMatchId());
        }
        if (pickBansInfo.size() >= 1) {
            proTeamOfficialMatch.setDireFirstPickHeroId(heroService.findByHeroId(pickBansInfo.get(0).getHeroId()).get().getId());
        }
        if (pickBansInfo.size() >= 2) {
            proTeamOfficialMatch.setDireSecondPickHeroId(heroService.findByHeroId(pickBansInfo.get(1).getHeroId()).get().getId());
        }
        if (pickBansInfo.size() >= 3) {
            proTeamOfficialMatch.setDireThirdPickHeroId(heroService.findByHeroId(pickBansInfo.get(2).getHeroId()).get().getId());
        }
        if (pickBansInfo.size() >= 4) {
            proTeamOfficialMatch.setDireFourthPickHeroId(heroService.findByHeroId(pickBansInfo.get(3).getHeroId()).get().getId());
        }
        if (pickBansInfo.size() >= 5) {
            proTeamOfficialMatch.setDireFifthPickHeroId(heroService.findByHeroId(pickBansInfo.get(4).getHeroId()).get().getId());
        }
    }

    private void fillDireBans(@NotNull List<PickBansInfo> pickBansInfo, @NotNull ProTeamOfficialMatch proTeamOfficialMatch) {
        if (pickBansInfo.size() < 7) {
            log.error("ProMatchesProcessingService:fillDireBans can't define all dire bans for match id {}", proTeamOfficialMatch.getMatchId());
        }
        if (pickBansInfo.size() >= 1) {
            proTeamOfficialMatch.setDireFirstBanHeroId(heroService.findByHeroId(pickBansInfo.get(0).getHeroId()).get().getId());
        }
        if (pickBansInfo.size() >= 2) {
            proTeamOfficialMatch.setDireSecondBanHeroId(heroService.findByHeroId(pickBansInfo.get(1).getHeroId()).get().getId());
        }
        if (pickBansInfo.size() >= 3) {
            proTeamOfficialMatch.setDireThirdBanHeroId(heroService.findByHeroId(pickBansInfo.get(2).getHeroId()).get().getId());
        }
        if (pickBansInfo.size() >= 4) {
            proTeamOfficialMatch.setDireFourthBanHeroId(heroService.findByHeroId(pickBansInfo.get(3).getHeroId()).get().getId());
        }
        if (pickBansInfo.size() >= 5) {
            proTeamOfficialMatch.setDireFifthBanHeroId(heroService.findByHeroId(pickBansInfo.get(4).getHeroId()).get().getId());
        }
        if (pickBansInfo.size() >= 6) {
            proTeamOfficialMatch.setDireSixthBanHeroId(heroService.findByHeroId(pickBansInfo.get(5).getHeroId()).get().getId());
        }
        if (pickBansInfo.size() >= 7) {
            proTeamOfficialMatch.setDireSeventhBanHeroId(heroService.findByHeroId(pickBansInfo.get(6).getHeroId()).get().getId());
        }
    }
}
