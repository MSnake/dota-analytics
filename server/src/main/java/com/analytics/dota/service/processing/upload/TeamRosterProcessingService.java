package com.analytics.dota.service.processing.upload;

import com.analytics.dota.db.model.ProPlayer;
import com.analytics.dota.db.model.ProTeam;
import com.analytics.dota.db.model.ProTeamRoster;
import com.analytics.dota.mapper.ModelMapper;
import com.analytics.dota.model.ProcessingDataType;
import com.analytics.dota.model.opendota.ProTeamRosterPlayerInfo;
import com.analytics.dota.service.ProPlayerService;
import com.analytics.dota.service.ProTeamRosterService;
import com.analytics.dota.service.ProTeamService;
import com.analytics.dota.service.opendota.OpenDotaClientService;
import com.analytics.dota.service.processing.OpenDotaDataProcessing;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Objects;
import java.util.Optional;

@Service
@Slf4j
public class TeamRosterProcessingService extends OpenDotaDataProcessing {

    private final static int DEFAULT_TEAM_SIZE = 5;

    private final ProTeamService proTeamService;
    private final ProPlayerService proPlayerService;
    private final ProTeamRosterService proTeamRosterService;
    private final TeamPlayersProcessingService playersProcessingService;

    public TeamRosterProcessingService(OpenDotaClientService openDotaClientService, ModelMapper mapper,
                                       ProTeamService proTeamService, ProPlayerService proPlayerService,
                                       ProTeamRosterService proTeamRosterService,
                                       TeamPlayersProcessingService playersProcessingService) {
        super(openDotaClientService, mapper);
        this.proTeamService = proTeamService;
        this.proPlayerService = proPlayerService;
        this.proTeamRosterService = proTeamRosterService;
        this.playersProcessingService = playersProcessingService;
    }

    @Override
    public ProcessingDataType getType() {
        return ProcessingDataType.PRO_TEAM_ROSTER;
    }

    @Override
    public void execute() {
        List<ProTeam> teams = proTeamService.findAll();
        teams.forEach(team -> {
            List<ProTeamRosterPlayerInfo> teamPlayersInfo = openDotaClientService.getTeamPlayersByTeamId(team.getTeamId());
            teamPlayersInfo.forEach(teamPlayerInfo -> {
                Optional<ProPlayer> foundedByAccountId = proPlayerService.findByAccountId(teamPlayerInfo.getAccountId());
                ProPlayer proPlayerData = foundedByAccountId.orElseGet(() -> playersProcessingService.createProPlayerData(teamPlayerInfo));
                Boolean isMember;
                if (Objects.isNull(teamPlayerInfo.getIsCurrentTeamMember())) {
                    isMember = teamPlayersInfo.size() == DEFAULT_TEAM_SIZE;
                } else isMember = teamPlayerInfo.getIsCurrentTeamMember();
                ProTeamRoster proTeamRoster = mapToProTeamRosterData(team, proPlayerData, isMember);
                Optional<ProTeamRoster> founded = proTeamRosterService.findByProTeamIdAndProPlayerId(proTeamRoster.getProTeamId(), proTeamRoster.getProPlayerId());
                if (founded.isPresent()) {
                    proTeamRoster.setId(founded.get().getId());
                    proTeamRoster.setStartDate(founded.get().getStartDate());
                    if (founded.get().getActiveMember() && proTeamRoster.getActiveMember() != founded.get().getActiveMember()) {
                        proTeamRoster.setEndDate(LocalDateTime.now());
                    }
                    proTeamRosterService.update(proTeamRoster);
                } else {
                    proTeamRosterService.create(proTeamRoster);
                }
            });
        });
    }

    private ProTeamRoster mapToProTeamRosterData(ProTeam proTeamData, ProPlayer proPlayerData, Boolean isMember) {
        ProTeamRoster result = new ProTeamRoster();
        result.setStartDate(LocalDateTime.now());
        result.setCaptain(false);
        result.setActiveMember(isMember);
        result.setProTeamId(proTeamData.getId());
        result.setProPlayerId(proPlayerData.getId());
        return result;
    }
}
