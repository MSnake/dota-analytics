package com.analytics.dota.service.processing.upload;

import com.analytics.dota.db.model.Event;
import com.analytics.dota.db.model.ProTeam;
import com.analytics.dota.db.model.ProTeamOfficialMatch;
import com.analytics.dota.db.model.TeamHeroBan;
import com.analytics.dota.db.model.TeamHeroPick;
import com.analytics.dota.mapper.ModelMapper;
import com.analytics.dota.model.ProcessingDataType;
import com.analytics.dota.model.opendota.MatchInfo;
import com.analytics.dota.model.opendota.PickBansInfo;
import com.analytics.dota.model.opendota.ProMatchInfo;
import com.analytics.dota.model.opendota.type.DotaSideType;
import com.analytics.dota.service.EventService;
import com.analytics.dota.service.HeroService;
import com.analytics.dota.service.ProTeamOfficialMatchService;
import com.analytics.dota.service.ProTeamService;
import com.analytics.dota.service.TeamHeroBanService;
import com.analytics.dota.service.TeamHeroPickService;
import com.analytics.dota.service.opendota.OpenDotaClientService;
import com.analytics.dota.service.processing.OpenDotaDataProcessing;
import com.analytics.dota.utils.exceptions.OpenDotaEmptyResponseException;
import jakarta.validation.constraints.NotNull;
import lombok.extern.slf4j.Slf4j;
import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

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
    private final TeamHeroPickService teamHeroPickService;
    private final TeamHeroBanService teamHeroBanService;
    private final ProTeamOfficialMatchService proTeamOfficialMatchService;
    private final ProMatchesProcessingService selfService;

    public ProMatchesProcessingService(OpenDotaClientService openDotaClientService, ModelMapper mapper,
                                       HeroService heroService, ProTeamService proTeamService, EventService eventService,
                                       TeamHeroPickService teamHeroPickService, TeamHeroBanService teamHeroBanService,
                                       ProTeamOfficialMatchService proTeamOfficialMatchService,
                                       @Lazy ProMatchesProcessingService selfService) {
        super(openDotaClientService, mapper);
        this.heroService = heroService;
        this.proTeamService = proTeamService;
        this.eventService = eventService;
        this.teamHeroPickService = teamHeroPickService;
        this.teamHeroBanService = teamHeroBanService;
        this.proTeamOfficialMatchService = proTeamOfficialMatchService;
        this.selfService = selfService;
    }

    @Override
    public ProcessingDataType getType() {
        return ProcessingDataType.PRO_TEAM_OFFICIAL_MATCH;
    }

    @Override
    public void execute() {
        uploadNewMatches();
        uploadMatches();
    }

    private void uploadNewMatches() {
        Optional<Long> maxMatchIdDb = proTeamOfficialMatchService.findMaxMatchId();
        if (maxMatchIdDb.isPresent()) {
            List<ProMatchInfo> proMatches = openDotaClientService.getProMatchesInfo();
            proMatches.forEach(proMatchInfo -> selfService.processProMatchInfo(proMatchInfo));
            Long minMatchId = proMatches.stream().map(ProMatchInfo::getMatchId).min(Long::compareTo).get();
            while (maxMatchIdDb.get() < minMatchId) {
                proMatches = openDotaClientService.getProMatchesInfoLessThanMatchId(minMatchId);
                proMatches.forEach(proMatchInfo -> selfService.processProMatchInfo(proMatchInfo));
                minMatchId = proMatches.stream().map(ProMatchInfo::getMatchId).min(Long::compareTo).get();
            }
        }
    }

    private void uploadMatches() {
        Long minMatchId = proTeamOfficialMatchService.findMinMatchId().orElse(null);
        if (minMatchId == null) {
            List<ProMatchInfo> proMatches = openDotaClientService.getProMatchesInfo();
            proMatches.forEach(proMatchInfo -> selfService.processProMatchInfo(proMatchInfo));
            minMatchId = proMatches.stream().map(ProMatchInfo::getMatchId).min(Long::compareTo).get();
        }
        Instant minMatchDate;
        Instant nowDate = Instant.now();
        do {
            List<ProMatchInfo> proMatches = openDotaClientService.getProMatchesInfoLessThanMatchId(minMatchId);
            proMatches.forEach(proMatchInfo -> selfService.processProMatchInfo(proMatchInfo));
            minMatchDate = proMatches.stream().map(ProMatchInfo::getStartTime).min(Instant::compareTo).get();
            minMatchId = proMatches.stream().map(ProMatchInfo::getMatchId).min(Long::compareTo).get();

        } while (minMatchDate.isAfter(nowDate.minus(STAT_PERIOD_DAYS, ChronoUnit.DAYS)));
    }

    @Transactional
    public void processProMatchInfo(ProMatchInfo proMatchInfo) {
        if (Objects.isNull(proMatchInfo.getMatchId())) {
            log.error("ProMatchesProcessingService:processProMatchInf can't define match id");
            return;
        }
        Optional<ProTeamOfficialMatch> founded = proTeamOfficialMatchService.findByMatchId(proMatchInfo.getMatchId());
        if (founded.isEmpty()) {
            Optional<ProTeamOfficialMatch> proTeamOfficialMatch = mapProMatchInfoToProTeamOfficialMatch(proMatchInfo);
            if (proTeamOfficialMatch.isPresent()) {
                proTeamOfficialMatchService.create(proTeamOfficialMatch.get());
            }
        }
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
        ProTeam direTeamId = getProTeamData(data.getDireTeamId());
        if (Objects.isNull(direTeamId)) {
            log.error("ProMatchesProcessingService:mapProMatchInfoToProTeamOfficialMatch can't define dire team for match id {}", data.getMatchId());
        } else {
            result.setDireTeamId(direTeamId.getId());
        }

        if (Objects.isNull(data.getRadiantTeamId())) {
            log.error("ProMatchesProcessingService:mapProMatchInfoToProTeamOfficialMatch can't define radiant team for match id {}", data.getMatchId());
            return Optional.empty();
        }
        ProTeam radiantTeamId = getProTeamData(data.getRadiantTeamId());
        if (Objects.isNull(radiantTeamId)) {
            log.error("ProMatchesProcessingService:mapProMatchInfoToProTeamOfficialMatch can't define radiant team for match id {}", data.getMatchId());
        } else {
            result.setRadiantTeamId(radiantTeamId.getId());
        }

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

    private ProTeam getProTeamData(Integer teamId) {
        try {
            Optional<ProTeam> founded = proTeamService.findByTeamId(teamId);
            if (founded.isEmpty()) {
                return openDotaClientService.getProTeam(teamId);
            }
            return founded.get();
        } catch (OpenDotaEmptyResponseException ex) {
            log.error("ProMatchesProcessingService::getProTeamData can't get team data. Details: {}", ex.getMessage());
            return null;
        }
    }

    private void fillPickBans(@NotNull List<PickBansInfo> sourcePickBansInfo, @NotNull ProTeamOfficialMatch proTeamOfficialMatch) {
        List<PickBansInfo> filteredPicksBansInfo = sourcePickBansInfo.stream()
                .filter(pickBan -> !pickBan.getIsPick() && pickBan.getTeam() == DotaSideType.RADIANT.getSideNumber())
                .sorted(Comparator.comparing(PickBansInfo::getOrder))
                .collect(Collectors.toList());
        if (filteredPicksBansInfo.isEmpty()) {
            log.error("ProMatchesProcessingService:fillPickBans empty radiant bans for match id {}", proTeamOfficialMatch.getMatchId());
        } else {
            if (filteredPicksBansInfo.size() < 5) {
                log.error("ProMatchesProcessingService:fillPickBans can't define all radiant bans for match id {}", proTeamOfficialMatch.getMatchId());
            }
            Optional<TeamHeroBan> radiantTeamBans = createTeamBan(filteredPicksBansInfo);
            if (radiantTeamBans.isPresent()) {
                proTeamOfficialMatch.setRadiantBansId(radiantTeamBans.get().getId());
            }
        }

        filteredPicksBansInfo = sourcePickBansInfo.stream()
                .filter(pickBan -> pickBan.getIsPick() && pickBan.getTeam() == DotaSideType.RADIANT.getSideNumber())
                .sorted(Comparator.comparing(PickBansInfo::getOrder))
                .collect(Collectors.toList());
        if (filteredPicksBansInfo.isEmpty()) {
            log.error("ProMatchesProcessingService:fillPickBans empty radiant picks for match id {}", proTeamOfficialMatch.getMatchId());
        } else {
            if (filteredPicksBansInfo.size() < 5) {
                log.error("ProMatchesProcessingService:fillPickBans can't define all radiant picks for match id {}", proTeamOfficialMatch.getMatchId());
            }
            Optional<TeamHeroPick> radiantTeamPicks = createTeamPick(filteredPicksBansInfo);
            if (radiantTeamPicks.isPresent()) {
                proTeamOfficialMatch.setRadiantPicksId(radiantTeamPicks.get().getId());
            }
        }
        filteredPicksBansInfo = sourcePickBansInfo.stream()
                .filter(pickBan -> !pickBan.getIsPick() && pickBan.getTeam() == DotaSideType.DIRE.getSideNumber())
                .sorted(Comparator.comparing(PickBansInfo::getOrder))
                .collect(Collectors.toList());
        if (filteredPicksBansInfo.isEmpty()) {
            log.error("ProMatchesProcessingService:fillPickBans empty dire bans for match id {}", proTeamOfficialMatch.getMatchId());
        } else {
            if (filteredPicksBansInfo.size() < 5) {
                log.error("ProMatchesProcessingService:fillPickBans can't define all dire bans for match id {}", proTeamOfficialMatch.getMatchId());
            }
            Optional<TeamHeroBan> direTeamBans = createTeamBan(filteredPicksBansInfo);
            if (direTeamBans.isPresent()) {
                proTeamOfficialMatch.setDireBansId(direTeamBans.get().getId());
            }
        }
        filteredPicksBansInfo = sourcePickBansInfo.stream()
                .filter(pickBan -> pickBan.getIsPick() && pickBan.getTeam() == DotaSideType.DIRE.getSideNumber())
                .sorted(Comparator.comparing(PickBansInfo::getOrder))
                .collect(Collectors.toList());
        if (filteredPicksBansInfo.isEmpty()) {
            log.error("ProMatchesProcessingService:fillPickBans empty dire picks for match id {}", proTeamOfficialMatch.getMatchId());
        } else {
            if (filteredPicksBansInfo.size() < 5) {
                log.error("ProMatchesProcessingService:fillPickBans can't define all dire picks for match id {}", proTeamOfficialMatch.getMatchId());
            }
            Optional<TeamHeroPick> direTeamPicks = createTeamPick(filteredPicksBansInfo);
            if (direTeamPicks.isPresent()) {
                proTeamOfficialMatch.setDirePicksId(direTeamPicks.get().getId());
            }
        }
    }

    private Optional<TeamHeroPick> createTeamPick(@NotNull List<PickBansInfo> pickBansInfo) {
        if (pickBansInfo.isEmpty()) {
            log.error("ProMatchesProcessingService:createTeamPick empty picks");
            return Optional.empty();
        }
        TeamHeroPick teamHeroPick = new TeamHeroPick();
        if (pickBansInfo.size() >= 1) {
            teamHeroPick.setFirstPickHeroId(heroService.findByHeroId(pickBansInfo.get(0).getHeroId()).get().getId());
        }
        if (pickBansInfo.size() >= 2) {
            teamHeroPick.setSecondPickHeroId(heroService.findByHeroId(pickBansInfo.get(1).getHeroId()).get().getId());
        }
        if (pickBansInfo.size() >= 3) {
            teamHeroPick.setThirdPickHeroId(heroService.findByHeroId(pickBansInfo.get(2).getHeroId()).get().getId());
        }
        if (pickBansInfo.size() >= 4) {
            teamHeroPick.setFourthPickHeroId(heroService.findByHeroId(pickBansInfo.get(3).getHeroId()).get().getId());
        }
        if (pickBansInfo.size() >= 5) {
            teamHeroPick.setFifthPickHeroId(heroService.findByHeroId(pickBansInfo.get(4).getHeroId()).get().getId());
        }
        return Optional.ofNullable(teamHeroPickService.create(teamHeroPick));
    }

    private Optional<TeamHeroBan> createTeamBan(@NotNull List<PickBansInfo> pickBansInfo) {
        if (pickBansInfo.isEmpty()) {
            log.error("ProMatchesProcessingService:createTeamBan empty bans");
            return Optional.empty();
        }
        TeamHeroBan teamHeroBan = new TeamHeroBan();
        if (pickBansInfo.size() >= 1) {
            teamHeroBan.setFirstBanHeroId(heroService.findByHeroId(pickBansInfo.get(0).getHeroId()).get().getId());
        }
        if (pickBansInfo.size() >= 2) {
            teamHeroBan.setSecondBanHeroId(heroService.findByHeroId(pickBansInfo.get(1).getHeroId()).get().getId());
        }
        if (pickBansInfo.size() >= 3) {
            teamHeroBan.setThirdBanHeroId(heroService.findByHeroId(pickBansInfo.get(2).getHeroId()).get().getId());
        }
        if (pickBansInfo.size() >= 4) {
            teamHeroBan.setFourthBanHeroId(heroService.findByHeroId(pickBansInfo.get(3).getHeroId()).get().getId());
        }
        if (pickBansInfo.size() >= 5) {
            teamHeroBan.setFifthBanHeroId(heroService.findByHeroId(pickBansInfo.get(4).getHeroId()).get().getId());
        }
        if (pickBansInfo.size() >= 6) {
            teamHeroBan.setSixthBanHeroId(heroService.findByHeroId(pickBansInfo.get(5).getHeroId()).get().getId());
        }
        if (pickBansInfo.size() >= 7) {
            teamHeroBan.setSeventhBanHeroId(heroService.findByHeroId(pickBansInfo.get(6).getHeroId()).get().getId());
        }
        return Optional.ofNullable(teamHeroBanService.create(teamHeroBan));
    }
}
