package com.analytics.dota.service.processing.upload;

import com.analytics.dota.db.model.ProTeam;
import com.analytics.dota.model.ProcessingDataType;
import com.analytics.dota.model.opendota.ProTeamRosterPlayerInfo;
import com.analytics.dota.service.ProTeamService;
import com.analytics.dota.service.opendota.OpenDotaClientService;
import com.analytics.dota.service.opendota.OpenDotaMapperHelper;
import com.analytics.dota.service.processing.OpenDotaDataProcessing;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@Slf4j
public class TeamPlayersProcessingService extends OpenDotaDataProcessing {

    private final ProTeamService proTeamService;

    public TeamPlayersProcessingService(OpenDotaClientService openDotaClientService, OpenDotaMapperHelper openDotaMapperHelper, ProTeamService proTeamService) {
        super(openDotaClientService, openDotaMapperHelper);
        this.proTeamService = proTeamService;
    }

    @Override
    public ProcessingDataType getType() {
        return ProcessingDataType.PRO_PLAYER;
    }

    /**
     * При загрузке про матчей сразу подтягиваются и информация об игроках, участвующих в этих матчах.
     * Данная загрузка нужна для того, чтобы предварительно загрузить список игроков, чтобы делать меньше запросов при загрузке про матчей
     * Делать ее не обязательно, но для ускорения можно
     */
    @Override
    public void execute() {
        List<ProTeam> teams = proTeamService.findAll();
        teams.forEach(team -> {
            List<ProTeamRosterPlayerInfo> teamPlayersInfo = openDotaClientService.getTeamPlayersByTeamId(team.getTeamId());
            teamPlayersInfo.forEach(openDotaMapperHelper::processProTeamRosterPlayerInfo);
        });
    }
}
