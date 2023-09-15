package com.analytics.dota.service;

import com.analytics.dota.db.model.ProPlayer;
import com.analytics.dota.db.model.ProPlayerStatistic;
import com.analytics.dota.db.model.ProTeamRoster;
import com.analytics.dota.db.model.query.ProPlayerHeroStatInfo;
import com.analytics.dota.model.ProTeamPlayerHeroesStatistic;
import com.analytics.dota.utils.NotFoundException;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
@Slf4j
public class StatisticService {

    private final ProPlayerStatisticService proPlayerStatisticService;
    private final ProPlayerService proPlayerService;
    private final ProTeamRosterService proTeamRosterService;

    public List<ProPlayerStatistic> findProTeamPlayersStatistic(String id) {
        List<ProTeamRoster> activeByTeamId = proTeamRosterService.findActiveByTeamId(id);
        if (activeByTeamId.isEmpty()) throw new NotFoundException("Not found active players in team with id: " + id);
        return activeByTeamId.stream().map(data -> {
            ProPlayerStatistic statistic;
            try {
                statistic = proPlayerStatisticService.getById(data.getProPlayerId());
            } catch (NotFoundException ex) {
                log.error("StatisticService::findProTeamPlayersStatistic not found player statistic for player id = " + data.getProPlayerId());
                ProPlayer playerInfo = proPlayerService.getById(data.getProPlayerId());
                statistic = new ProPlayerStatistic();
                statistic.setProPlayerId(playerInfo.getId());
                statistic.setPlayerName(playerInfo.getName());
                statistic.setCountryCode(playerInfo.getCountryCode());
            }
            return statistic;
        }).toList();
    }

    public List<ProTeamPlayerHeroesStatistic> findProTeamPlayersHeroesStatistic(String id, Integer topCount) {
        List<ProTeamRoster> activeByTeamId = proTeamRosterService.findActiveByTeamId(id);
        if (activeByTeamId.isEmpty()) throw new NotFoundException("Not found active players in team with id: " + id);
        return activeByTeamId.stream()
                .map(data -> wrapToProTeamPlayerHeroesStatistic(id, proPlayerStatisticService.findPlayerHeroesStatistic(data.getProPlayerId(), topCount)))
                .toList();
    }

    private ProTeamPlayerHeroesStatistic wrapToProTeamPlayerHeroesStatistic(String proTeamId, List<ProPlayerHeroStatInfo> proPlayerHeroStatInfo) {
        ProTeamPlayerHeroesStatistic result = new ProTeamPlayerHeroesStatistic();
        proPlayerHeroStatInfo.stream().findAny().ifPresent(data -> result.setProPlayerId(data.getProPlayerId()));
        result.setProTeamId(proTeamId);
        result.setHeroStatInfo(proPlayerHeroStatInfo);
        return result;

    }


}
