package com.analytics.dota.service.opendota;

import com.analytics.dota.db.model.ProTeam;
import com.analytics.dota.mapper.ModelMapper;
import com.analytics.dota.model.opendota.HeroInfo;
import com.analytics.dota.model.opendota.ItemInfo;
import com.analytics.dota.model.opendota.MatchInfo;
import com.analytics.dota.model.opendota.ProMatchInfo;
import com.analytics.dota.model.opendota.ProTeamRosterPlayerInfo;
import com.analytics.dota.model.opendota.TeamInfo;
import com.analytics.dota.model.opendota.playerInfo.PlayerInfo;
import com.analytics.dota.service.HeroService;
import com.analytics.dota.service.ItemService;
import com.analytics.dota.service.ProTeamOfficialMatchService;
import com.analytics.dota.service.ProTeamService;
import com.analytics.dota.utils.exceptions.OpenDotaEmptyResponseException;
import jakarta.validation.constraints.NotNull;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

@Service
@RequiredArgsConstructor
@Slf4j
public class OpenDotaClientService {

    private final OpenDotaClient openDotaClient;
    private final ItemService itemService;
    private final HeroService heroService;
    private final ProTeamService proTeamService;
    private final ProTeamOfficialMatchService proTeamOfficialMatchService;
    private final ModelMapper mapper;

    public Map<String, ItemInfo> getAllItemsInfo() {
        return openDotaClient.getAllItems();
    }

    public Map<String, HeroInfo> getAllHeroesInfo() {
        return openDotaClient.getAllHeroes();
    }

    public TeamInfo getTeamInfo(@NotNull Integer proTeamId) {
        TeamInfo result = openDotaClient.getTeamById(proTeamId);
        if (result == null) {
            throw new OpenDotaEmptyResponseException("Empty response from open dota for team id = " + proTeamId);
        }
        return result;
    }

    public List<TeamInfo> getTeamsInfoByPage(@NotNull Integer pageNumber) {
        return openDotaClient.getTeamsByPage(pageNumber);
    }

    public List<ProMatchInfo> getProMatchesInfo() {
        return openDotaClient.getProMatches();
    }

    public List<ProMatchInfo> getProMatchesInfoLessThanMatchId(@NotNull Long matchId) {
        return openDotaClient.getProMatchesLessThanMatchId(matchId);
    }

    public ProTeam getProTeam(@NotNull Integer proTeamId) {
        TeamInfo teamsById = getTeamInfo(proTeamId);
        ProTeam proTeam = mapper.teamInfoToProTeam(teamsById);
        return proTeamService.create(proTeam);
    }

    public List<ProTeamRosterPlayerInfo> getTeamPlayersByTeamId(@NotNull Integer proTeamId) {
        return openDotaClient.getTeamPlayersByTeamId(proTeamId);
    }

    public PlayerInfo getPlayerInfo(@NotNull Long accountId) {
        return openDotaClient.getPlayerInfo(accountId);
    }

    public MatchInfo getMatchInfoById(@NotNull Long matchId) {
        MatchInfo result = openDotaClient.getMatchById(matchId);
        if (result == null) {
            throw new OpenDotaEmptyResponseException("Empty response from open dota for match id = " + matchId);
        }
        return result;
    }
}
