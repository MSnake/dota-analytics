package com.analytics.dota.service.processing.upload;

import com.analytics.dota.db.model.Event;
import com.analytics.dota.db.model.Hero;
import com.analytics.dota.db.model.ProPlayerOfficialMatch;
import com.analytics.dota.db.model.ProTeam;
import com.analytics.dota.db.model.ProTeamOfficialMatch;
import com.analytics.dota.db.model.ProTeamOfficialPickBan;
import com.analytics.dota.mapper.EventModelMapper;
import com.analytics.dota.mapper.ProTeamOfficialMatchModelMapper;
import com.analytics.dota.model.ProcessingDataType;
import com.analytics.dota.model.opendota.ProMatchInfo;
import com.analytics.dota.model.opendota.matches.MatchInfo;
import com.analytics.dota.model.opendota.matches.MatchPickBansInfo;
import com.analytics.dota.model.opendota.type.DotaSideType;
import com.analytics.dota.service.EventService;
import com.analytics.dota.service.HeroService;
import com.analytics.dota.service.ProPlayerOfficialMatchService;
import com.analytics.dota.service.ProTeamOfficialMatchService;
import com.analytics.dota.service.ProTeamOfficialPickBanService;
import com.analytics.dota.service.opendota.OpenDotaClientService;
import com.analytics.dota.service.opendota.OpenDotaMapperHelper;
import com.analytics.dota.service.processing.OpenDotaDataProcessing;
import com.analytics.dota.utils.AnalyticsDotaException;
import jakarta.validation.constraints.NotNull;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.StringUtils;

import java.time.Instant;
import java.time.LocalTime;
import java.time.ZoneOffset;
import java.time.temporal.ChronoUnit;
import java.util.Comparator;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.concurrent.atomic.AtomicInteger;

import static java.util.stream.Collectors.toList;

/**
 * Основной сервис загрузки про матчей команд
 * В процессе загрузки получаем информацию о
 * - Матче
 * - Командах
 * - Пиках/Банах
 * - Событии
 * - Матчей игроков
 */
@Service
@Slf4j
public class ProMatchesProcessingService extends OpenDotaDataProcessing {

    private final HeroService heroService;
    private final EventService eventService;
    private final ProTeamOfficialMatchService proTeamOfficialMatchService;
    private final ProPlayerOfficialMatchService proPlayerOfficialMatchService;
    private final ProTeamOfficialPickBanService proTeamOfficialPickBanService;
    private final EventModelMapper eventModelMapper;
    private final ProTeamOfficialMatchModelMapper proTeamOfficialMatchModelMapper;
    private final ProMatchesProcessingService selfService;
    private final Integer statPeriod;

    public ProMatchesProcessingService(OpenDotaClientService openDotaClientService, OpenDotaMapperHelper openDotaMapperHelper,
                                       HeroService heroService, EventService eventService,
                                       ProTeamOfficialMatchService proTeamOfficialMatchService,
                                       ProPlayerOfficialMatchService proPlayerOfficialMatchService,
                                       ProTeamOfficialPickBanService proTeamOfficialPickBanService,
                                       EventModelMapper eventModelMapper, ProTeamOfficialMatchModelMapper proTeamOfficialMatchModelMapper,
                                       @Lazy ProMatchesProcessingService selfService,
                                       @Value("${app.processing.period}") Integer statPeriod) {
        super(openDotaClientService, openDotaMapperHelper);
        this.heroService = heroService;
        this.eventService = eventService;
        this.proTeamOfficialMatchService = proTeamOfficialMatchService;
        this.proPlayerOfficialMatchService = proPlayerOfficialMatchService;
        this.proTeamOfficialPickBanService = proTeamOfficialPickBanService;
        this.eventModelMapper = eventModelMapper;
        this.proTeamOfficialMatchModelMapper = proTeamOfficialMatchModelMapper;
        this.statPeriod = statPeriod;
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
        Long maxMatchIdDb = proTeamOfficialMatchService.findMaxMatchId().orElse(null);
        if (Objects.nonNull(maxMatchIdDb)) {
            List<ProMatchInfo> proMatches = openDotaClientService.getProMatchesInfo();
            List<ProMatchInfo> toUpload = proMatches.stream()
                    .filter(data -> data.getMatchId() > maxMatchIdDb)
                    .toList();
            toUpload.forEach(selfService::processProMatchInfo);
            Long minMatchId = proMatches.stream().map(ProMatchInfo::getMatchId).min(Long::compareTo).orElse(Long.MIN_VALUE);
            while (maxMatchIdDb < minMatchId) {
                proMatches = openDotaClientService.getProMatchesInfoLessThanMatchId(minMatchId);
                toUpload = proMatches.stream().filter(data -> data.getMatchId() > maxMatchIdDb).collect(toList());
                toUpload.forEach(selfService::processProMatchInfo);
                minMatchId = proMatches.stream().map(ProMatchInfo::getMatchId).min(Long::compareTo).orElse(Long.MIN_VALUE);
            }
        }
    }

    private void uploadMatches() {
        Long minMatchId = proTeamOfficialMatchService.findMinMatchId().orElse(null);
        if (Objects.isNull(minMatchId)) {
            List<ProMatchInfo> uploaded = uploadMatchesLessThanMatchId(minMatchId);
            minMatchId = uploaded.stream().map(ProMatchInfo::getMatchId).min(Long::compareTo).orElse(Long.MIN_VALUE);
        }
        String minMatchIdStringValue = minMatchId.toString();
        ProTeamOfficialMatch proTeamOfficialMatch = proTeamOfficialMatchService.findByMatchId(minMatchId)
                .orElseThrow(() -> new AnalyticsDotaException("ProMatchesProcessingService::uploadMatches not found pro team official match by id = " + minMatchIdStringValue));
        Instant minMatchDate = proTeamOfficialMatch.getMatchDate().toInstant(ZoneOffset.UTC);
        Instant startAnalyzed = Instant.now().minus(statPeriod, ChronoUnit.DAYS);
        while (minMatchDate.isAfter(startAnalyzed)) {
            List<ProMatchInfo> uploaded = uploadMatchesLessThanMatchId(minMatchId);
            minMatchDate = uploaded.stream().map(ProMatchInfo::getStartTime).min(Instant::compareTo).orElse(startAnalyzed);
            minMatchId = uploaded.stream().map(ProMatchInfo::getMatchId).min(Long::compareTo).orElse(Long.MIN_VALUE);
        }
    }

    public List<ProMatchInfo> uploadMatchesLessThanMatchId(Long matchId) {
        List<ProMatchInfo> proMatches;
        if (Objects.isNull(matchId)) {
            proMatches = openDotaClientService.getProMatchesInfo();
        } else {
            proMatches = openDotaClientService.getProMatchesInfoLessThanMatchId(matchId);
        }
        List<ProMatchInfo> toUpload = proMatches.stream()
                .filter(data -> Objects.nonNull(data.getStartTime()))
                .toList();
        toUpload.forEach(selfService::processProMatchInfo);
        return toUpload;
    }

    @Transactional
    public void processProMatchInfo(ProMatchInfo proMatchInfo) {
        if (Objects.isNull(proMatchInfo.getMatchId())) {
            log.error("ProMatchesProcessingService:processProMatchInf can't define match id");
            return;
        }
        Optional<ProTeamOfficialMatch> founded = proTeamOfficialMatchService.findByMatchId(proMatchInfo.getMatchId());
        if (founded.isEmpty()) {
            MatchInfo matchInfo = openDotaClientService.getMatchInfoById(proMatchInfo.getMatchId());
            Optional<ProTeamOfficialMatch> proTeamOfficialMatch = mapProMatchInfoToProTeamOfficialMatch(proMatchInfo, matchInfo);
            if (proTeamOfficialMatch.isPresent()) {
                ProTeamOfficialMatch createdOfficialMatch = proTeamOfficialMatchService.create(proTeamOfficialMatch.get());
                fillPicksBans(matchInfo.getPicksBans(), createdOfficialMatch.getId(), createdOfficialMatch.getRadiantTeamId(), createdOfficialMatch.getDireTeamId());
                matchInfo.getPlayers().forEach(data -> {
                    ProPlayerOfficialMatch proPlayerOfficialMatch = openDotaMapperHelper.mapMatchPlayerInfoToProPlayerOfficialMatch(data, matchInfo.getObjectives()).orElse(null);
                    if (Objects.nonNull(proPlayerOfficialMatch)) {
                        proPlayerOfficialMatch.setProTeamOfficialMatchId(createdOfficialMatch.getId());
                        Optional<ProPlayerOfficialMatch> foundedMatchInfo = proPlayerOfficialMatchService.findByMatchIdAndProPlayerId(proPlayerOfficialMatch.getMatchId(), proPlayerOfficialMatch.getProPlayerId());
                        if (foundedMatchInfo.isEmpty()) {
                            proPlayerOfficialMatchService.create(proPlayerOfficialMatch);
                        }
                    }
                });
            }
        }
    }

    private Optional<ProTeamOfficialMatch> mapProMatchInfoToProTeamOfficialMatch(ProMatchInfo proMatchInfo, MatchInfo matchInfo) {
        ProTeamOfficialMatch result = proTeamOfficialMatchModelMapper.proMatchInfoToProTeamOfficialMatch(proMatchInfo);
        if (Objects.isNull(proMatchInfo.getMatchId())) {
            log.error("ProMatchesProcessingService:mapProMatchInfoToProTeamOfficialMatch can't define match id");
            return Optional.empty();
        }

        if (Objects.isNull(proMatchInfo.getDireTeamId())) {
            log.error("ProMatchesProcessingService:mapProMatchInfoToProTeamOfficialMatch can't define dire team for match id {}", proMatchInfo.getMatchId());
            return Optional.empty();
        }
        ProTeam direTeamId = openDotaMapperHelper.getProTeamData(proMatchInfo.getDireTeamId());
        if (Objects.isNull(direTeamId)) {
            log.error("ProMatchesProcessingService:mapProMatchInfoToProTeamOfficialMatch can't define dire team for match id {}", proMatchInfo.getMatchId());
        } else {
            result.setDireTeamId(direTeamId.getId());
        }

        if (Objects.isNull(proMatchInfo.getRadiantTeamId())) {
            log.error("ProMatchesProcessingService:mapProMatchInfoToProTeamOfficialMatch can't define radiant team for match id {}", proMatchInfo.getMatchId());
            return Optional.empty();
        }
        ProTeam radiantTeamId = openDotaMapperHelper.getProTeamData(proMatchInfo.getRadiantTeamId());
        if (Objects.isNull(radiantTeamId)) {
            log.error("ProMatchesProcessingService:mapProMatchInfoToProTeamOfficialMatch can't define radiant team for match id {}", proMatchInfo.getMatchId());
        } else {
            result.setRadiantTeamId(radiantTeamId.getId());
        }

        if (Objects.isNull(matchInfo)) {
            log.error("ProMatchesProcessingService:mapProMatchInfoToProTeamOfficialMatch can't define match info for match id {}", proMatchInfo.getMatchId());
            return Optional.empty();
        }
        if (Objects.isNull(matchInfo.getPicksBans())) {
            log.error("ProMatchesProcessingService:mapProMatchInfoToProTeamOfficialMatch can't define pick/bans for match id {}", proMatchInfo.getMatchId());
            return Optional.empty();
        }
        Event event = eventService.findByEventId(matchInfo.getLeagueId())
                .orElseGet(() -> eventService.create(eventModelMapper.leagueInfoToEvent(matchInfo.getLeague())));
        result.setEventId(event.getId());
        result.setFirstBloodTime(LocalTime.ofSecondOfDay(matchInfo.getFirstBloodTime()));
        result.setLobbyType(matchInfo.getLobbyType());
        return Optional.of(result);

    }

    private void fillPicksBans(@NotNull List<MatchPickBansInfo> sourceMatchPickBansInfo, @NotNull String proMatchId, String radiantTeamId, String direTeamId) {
        List<MatchPickBansInfo> filteredPicksBansInfo = sourceMatchPickBansInfo.stream()
                .filter(pickBan -> Objects.equals(pickBan.getTeam(), DotaSideType.RADIANT.getSideNumber()))
                .sorted(Comparator.comparing(MatchPickBansInfo::getOrder))
                .collect(toList());
        if (StringUtils.hasText(radiantTeamId)) {
            createProTeamOfficialPicksBans(filteredPicksBansInfo, proMatchId, radiantTeamId);
        } else {
            log.error("ProMatchesProcessingService:fillPicksBans radiant pro team is undefined in pro match id {}", proMatchId);
        }

        filteredPicksBansInfo = sourceMatchPickBansInfo.stream()
                .filter(pickBan -> Objects.equals(pickBan.getTeam(), DotaSideType.DIRE.getSideNumber()))
                .sorted(Comparator.comparing(MatchPickBansInfo::getOrder))
                .collect(toList());
        if (StringUtils.hasText(direTeamId)) {
            createProTeamOfficialPicksBans(filteredPicksBansInfo, proMatchId, direTeamId);
        } else {
            log.error("ProMatchesProcessingService:fillPicksBans dire pro team is undefined in pro match id {}", proMatchId);
        }
    }

    private void createProTeamOfficialPicksBans(@NotNull List<MatchPickBansInfo> matchPickBansInfo, @NotNull String proMatchId, @NotNull String proTeamId) {
        if (matchPickBansInfo.isEmpty()) {
            log.error("ProMatchesProcessingService:createTeamPickBan empty picks/bans for pro team id {} in pro match id {}", proTeamId, proMatchId);
            return;
        }
        if (matchPickBansInfo.size() < 12) {
            log.error("ProMatchesProcessingService:createTeamPicksBans can't define all picks/bans for team {} in pro match id {}", proTeamId, proMatchId);
        }
        List<MatchPickBansInfo> pickList = matchPickBansInfo.stream()
                .filter(data -> Objects.nonNull(data.getHeroId()) && Objects.nonNull(data.getIsPick()) && Objects.nonNull(data.getOrder()))
                .filter(MatchPickBansInfo::getIsPick)
                .sorted(Comparator.comparing(MatchPickBansInfo::getOrder))
                .toList();

        if (pickList.size() < 5) {
            log.error("ProMatchesProcessingService:createTeamPicksBans can't define all picks for team {} in pro match id {}", proTeamId, proMatchId);
        }
        AtomicInteger pickOrder = new AtomicInteger(1);
        pickList.forEach(data -> {
            Optional<Hero> foundedHero = heroService.findByHeroId(data.getHeroId());
            foundedHero.ifPresent(hero -> savePickBan(proMatchId, proTeamId, data.getIsPick(), pickOrder.getAndIncrement(), hero.getId()));
        });
        List<MatchPickBansInfo> banList = matchPickBansInfo.stream()
                .filter(data -> Objects.nonNull(data.getHeroId()) && Objects.nonNull(data.getIsPick()) && Objects.nonNull(data.getOrder()))
                .filter(data -> !data.getIsPick())
                .sorted(Comparator.comparing(MatchPickBansInfo::getOrder))
                .toList();

        if (banList.size() < 7) {
            log.error("ProMatchesProcessingService:createTeamPicksBans can't define all bans for team {} in pro match id {}", proTeamId, proMatchId);
        }

        AtomicInteger banOrder = new AtomicInteger(1);
        banList.forEach(data -> {
            Optional<Hero> foundedHero = heroService.findByHeroId(data.getHeroId());
            foundedHero.ifPresent(hero -> savePickBan(proMatchId, proTeamId, data.getIsPick(), banOrder.getAndIncrement(), hero.getId()));
        });
    }

    private void savePickBan(@NotNull String matchId, @NotNull String teamId, @NotNull Boolean isPick, @NotNull Integer order, String heroId) {
        if (!StringUtils.hasText(heroId)) {
            log.error("MigratePickBanDataService::savePickBan empty hero id in match {}, team {} with pick marker {}", matchId, teamId, isPick);
            log.error("MigratePickBanDataService::savePickBan new pick/ban entity not created!");
            return;
        }
        boolean canMigrate = proTeamOfficialPickBanService.findTheSame(matchId, teamId, heroId).isEmpty();
        if (canMigrate) {
            proTeamOfficialPickBanService.create(createPickBan(matchId, teamId, isPick, order, heroId));
        }
    }

    private ProTeamOfficialPickBan createPickBan(String matchId, String teamId, Boolean isPick, Integer order, String heroId) {
        ProTeamOfficialPickBan result = new ProTeamOfficialPickBan();
        result.setProTeamOfficialMatchId(matchId);
        result.setProTeamId(teamId);
        result.setIsPick(isPick);
        result.setOrder(order);
        result.setHeroId(heroId);
        return result;
    }
}
