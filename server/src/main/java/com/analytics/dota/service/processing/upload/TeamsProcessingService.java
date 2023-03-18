package com.analytics.dota.service.processing.upload;

import com.analytics.dota.db.model.ProTeam;
import com.analytics.dota.mapper.ModelMapper;
import com.analytics.dota.model.ProcessingDataType;
import com.analytics.dota.model.opendota.TeamInfo;
import com.analytics.dota.service.opendota.OpenDotaClientService;
import com.analytics.dota.service.ProTeamService;
import com.analytics.dota.service.processing.OpenDotaDataProcessing;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@Slf4j
public class TeamsProcessingService extends OpenDotaDataProcessing {

    private final static Double MIN_TEAM_RATING = Double.valueOf(1150);

    private final ProTeamService proTeamService;

    public TeamsProcessingService(OpenDotaClientService openDotaClientService, ModelMapper mapper, ProTeamService proTeamService) {
        super(openDotaClientService, mapper);
        this.proTeamService = proTeamService;
    }

    @Override
    public ProcessingDataType getType() {
        return ProcessingDataType.PRO_TEAM;
    }

    @Override
    public void execute() {
        Integer currentPage = 0;
        Double minRating = Double.MAX_VALUE;
        while (minRating > MIN_TEAM_RATING) {
            List<TeamInfo> teamsByPage = openDotaClientService.getTeamsInfoByPage(currentPage++);
            minRating = teamsByPage.stream().map(TeamInfo::getRating).min(Double::compareTo).orElse(0d);
            teamsByPage.stream().filter(data -> data.getRating() >= MIN_TEAM_RATING).forEach(data -> {
                ProTeam proTeam = mapper.teamInfoToProTeam(data);
                proTeamService.create(proTeam);
            });
        }
    }
}
