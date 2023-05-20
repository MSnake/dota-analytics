package com.analytics.dota.service.processing.upload;

import com.analytics.dota.db.model.ProPlayerOfficialMatch;
import com.analytics.dota.db.model.ProTeamOfficialMatch;
import com.analytics.dota.mapper.ModelMapper;
import com.analytics.dota.model.ProcessingDataType;
import com.analytics.dota.model.opendota.matches.MatchInfo;
import com.analytics.dota.service.ProPlayerOfficialMatchService;
import com.analytics.dota.service.ProTeamOfficialMatchService;
import com.analytics.dota.service.ProTeamService;
import com.analytics.dota.service.opendota.OpenDotaClientService;
import com.analytics.dota.service.opendota.OpenDotaMapperHelper;
import com.analytics.dota.service.processing.OpenDotaDataProcessing;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Service;

import java.util.Objects;
import java.util.Optional;

@Service
@Slf4j
public class TeamPlayerOfficialMatchProcessingService extends OpenDotaDataProcessing {
    private final static Integer PAGE_SIZE = 100;

    private final ProTeamService proTeamService;
    private final ProTeamOfficialMatchService proTeamOfficialMatchService;
    private final ProPlayerOfficialMatchService proPlayerOfficialMatchService;

    public TeamPlayerOfficialMatchProcessingService(OpenDotaClientService openDotaClientService, OpenDotaMapperHelper openDotaMapperHelper,
                                                    ModelMapper mapper, ProTeamService proTeamService, ProTeamOfficialMatchService proTeamOfficialMatchService,
                                                    ProPlayerOfficialMatchService proPlayerOfficialMatchService) {
        super(openDotaClientService, openDotaMapperHelper, mapper);
        this.proTeamService = proTeamService;
        this.proTeamOfficialMatchService = proTeamOfficialMatchService;
        this.proPlayerOfficialMatchService = proPlayerOfficialMatchService;
    }

    @Override
    public ProcessingDataType getType() {
        return ProcessingDataType.PRO_PLAYER_OFFICIAL_MATCH;
    }

    /**
     * При загрузке про матчей сразу подтягиваются и информация об играх игроков в этих матчах.
     * Данная загрузка нужна для того, чтобы в случае в ряде случаев дозагружать отдельно только информацию по играм игроков про матчей
     */
    @Override
    public void execute() {
        log.info("COUNT PRO TEAM OFFICIAL MATCHES WITHOUT PRO PLAYER OFFICIAL MATCHES {}", proTeamOfficialMatchService.countWithoutProPlayerMatches());
        int currentPage = 0;
        boolean hasNext = true;
        log.info("PAGE # {}", currentPage);
        while (hasNext) {
            log.info("PAGE # {}", currentPage);
            Page<ProTeamOfficialMatch> withoutProPlayerMatches = proTeamOfficialMatchService.findWithoutProPlayerMatches(PAGE_SIZE, currentPage);
            hasNext = withoutProPlayerMatches.hasNext();
            withoutProPlayerMatches.get().forEach(proTeamOfficialMatch -> {
                MatchInfo matchInfo = openDotaClientService.getMatchInfoById(proTeamOfficialMatch.getMatchId());
                matchInfo.getPlayers().forEach(data -> {
                    ProPlayerOfficialMatch proPlayerOfficialMatch = openDotaMapperHelper
                            .mapMatchPlayerInfoToProPlayerOfficialMatch(data, matchInfo.getObjectives()).orElse(null);
                    if (Objects.nonNull(proPlayerOfficialMatch)) {
                        proPlayerOfficialMatch.setProTeamOfficialMatchId(proTeamOfficialMatch.getId());
                        Optional<ProPlayerOfficialMatch> foundedMatchInfo = proPlayerOfficialMatchService
                                .findByMatchIdAndProPlayerId(proPlayerOfficialMatch.getMatchId(), proPlayerOfficialMatch.getProPlayerId());
                        if (foundedMatchInfo.isEmpty()) {
                            proPlayerOfficialMatchService.create(proPlayerOfficialMatch);
                        }
                    }
                });
            });
        }
    }

}
