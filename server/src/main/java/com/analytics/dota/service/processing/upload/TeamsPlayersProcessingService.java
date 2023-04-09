package com.analytics.dota.service.processing.upload;

import com.analytics.dota.db.model.ProPlayer;
import com.analytics.dota.db.model.ProTeam;
import com.analytics.dota.mapper.ModelMapper;
import com.analytics.dota.model.ProcessingDataType;
import com.analytics.dota.model.opendota.ProTeamRosterPlayerInfo;
import com.analytics.dota.model.opendota.playerInfo.PlayerInfo;
import com.analytics.dota.model.opendota.playerInfo.PlayerProfileInfo;
import com.analytics.dota.service.ProPlayerService;
import com.analytics.dota.service.ProTeamService;
import com.analytics.dota.service.opendota.OpenDotaClientService;
import com.analytics.dota.service.processing.OpenDotaDataProcessing;
import io.micrometer.common.util.StringUtils;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Objects;
import java.util.Optional;

@Service
@Slf4j
public class TeamsPlayersProcessingService extends OpenDotaDataProcessing {

    private final static String DEFAULT_PLAYER_NAME = "Unknown";

    private final ProTeamService proTeamService;
    private final ProPlayerService proPlayerService;

    public TeamsPlayersProcessingService(OpenDotaClientService openDotaClientService, ModelMapper mapper,
                                         ProTeamService proTeamService, ProPlayerService proPlayerService) {
        super(openDotaClientService, mapper);
        this.proTeamService = proTeamService;
        this.proPlayerService = proPlayerService;
    }

    @Override
    public ProcessingDataType getType() {
        return ProcessingDataType.PRO_PLAYER;
    }

    @Override
    public void execute() {
        List<ProTeam> teams = proTeamService.findAll();
        teams.forEach(team -> {
            List<ProTeamRosterPlayerInfo> teamPlayersInfo = openDotaClientService.getTeamPlayersByTeamId(team.getTeamId());
            teamPlayersInfo.forEach(teamPlayerInfo -> {
                PlayerInfo playerInfo = openDotaClientService.getPlayerInfo(teamPlayerInfo.getAccountId());
                if (Objects.isNull(playerInfo.getProfile())) {
                    log.error("TeamsPlayersProcessingService:execute empty player profile with account id {}", teamPlayerInfo.getAccountId());
                    playerInfo.setProfile(new PlayerProfileInfo());
                }
                if (Objects.isNull(playerInfo.getProfile().getAccountId())) {
                    log.error("TeamsPlayersProcessingService:execute empty player account id in profile when get player info by account id {}", teamPlayerInfo.getAccountId());
                    playerInfo.getProfile().setAccountId(teamPlayerInfo.getAccountId());
                }
                ProPlayer proPlayer = mapPlayerInfoToProPlayer(playerInfo);
                Optional<ProPlayer> founded = proPlayerService.findByAccountId(proPlayer.getAccountId());
                if (founded.isPresent()) {
                    proPlayer.setId(founded.get().getId());
                    proPlayerService.update(proPlayer);
                } else {
                    proPlayerService.create(proPlayer);
                }
            });
        });
    }

    private ProPlayer mapPlayerInfoToProPlayer(PlayerInfo playerInfo) {
        ProPlayer result = new ProPlayer();
        result.setSteamId(playerInfo.getProfile().getSteamId());
        result.setAccountId(playerInfo.getProfile().getAccountId());
        String name = StringUtils.isNotEmpty(playerInfo.getProfile().getName()) ? playerInfo.getProfile().getName() : playerInfo.getProfile().getPersonaName();
        if (StringUtils.isEmpty(name)) {
            log.error("TeamsPlayersProcessingService:mapPlayerInfoToProPlayer player name for account id {}", playerInfo.getProfile().getAccountId());
            name = DEFAULT_PLAYER_NAME;
        }
        result.setName(name);
        result.setCountryCode(playerInfo.getProfile().getLocCountryCode());
        result.setPhotoUrl(playerInfo.getProfile().getAvatarFull());
        result.setSteamUrl(playerInfo.getProfile().getProfileurl());
        return result;
    }
}
