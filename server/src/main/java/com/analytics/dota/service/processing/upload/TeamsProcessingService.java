package com.analytics.dota.service.processing.upload;

import com.analytics.dota.db.model.ProTeam;
import com.analytics.dota.mapper.ProTeamModelMapper;
import com.analytics.dota.model.ProcessingDataType;
import com.analytics.dota.model.opendota.TeamInfo;
import com.analytics.dota.service.ProTeamService;
import com.analytics.dota.service.opendota.OpenDotaClientService;
import com.analytics.dota.service.opendota.OpenDotaMapperHelper;
import com.analytics.dota.service.processing.OpenDotaDataProcessing;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Objects;
import java.util.Optional;

@Service
@Slf4j
public class TeamsProcessingService extends OpenDotaDataProcessing {
    private final static Double MIN_TEAM_RATING = 1150.0;

    private final ProTeamService proTeamService;
    private final ProTeamModelMapper proTeamModelMapper;

    public TeamsProcessingService(OpenDotaClientService openDotaClientService, OpenDotaMapperHelper openDotaMapperHelper,
                                  ProTeamService proTeamService, ProTeamModelMapper proTeamModelMapper) {
        super(openDotaClientService, openDotaMapperHelper);
        this.proTeamService = proTeamService;
        this.proTeamModelMapper = proTeamModelMapper;
    }

    @Override
    public ProcessingDataType getType() {
        return ProcessingDataType.PRO_TEAM;
    }

    /**
     * При загрузке про матчей сразу подтягиваются и команды, участвующие в этих матчах.
     * Данная загрузка нужна для того чтобы предварительно загрузить список команд, чтобы делать меньше запросов при загрузке про матчей
     * А так же для обновления информации о командах
     */
    @Override
    public void execute() {
        int currentPage = 0;
        double minRating = Double.MAX_VALUE;
        while (minRating > MIN_TEAM_RATING) {
            List<TeamInfo> teamsByPage = openDotaClientService.getTeamsInfoByPage(currentPage++);
            minRating = teamsByPage.stream().map(TeamInfo::getRating).min(Double::compareTo).orElse(0d);
            teamsByPage.stream()
                    .filter(data -> Objects.nonNull(data.getRating()) && data.getRating() >= MIN_TEAM_RATING)
                    .forEach(data -> {
                        ProTeam proTeam = proTeamModelMapper.teamInfoToProTeam(data);
                        Optional<ProTeam> founded = proTeamService.findByTeamId(proTeam.getTeamId());
                        if (founded.isPresent()) {
                            proTeam.setId(founded.get().getId());
                            proTeam.setImageId(founded.get().getImageId());
                            proTeamService.update(proTeam);
                        } else {
                            proTeamService.create(proTeam);
                        }
                    });
        }
    }
}
