package com.analytics.dota.service;

import com.analytics.dota.db.model.ProPlayer;
import com.analytics.dota.db.model.ProPlayerStatistic;
import com.analytics.dota.db.model.ProTeamRoster;
import com.analytics.dota.db.model.query.ProPlayerHeroStatInfo;
import com.analytics.dota.db.model.query.ProTeamPicksBansStatisticInfo;
import com.analytics.dota.model.ProTeamPicksBansStatistic;
import com.analytics.dota.model.ProTeamPlayerHeroesStatistic;
import com.analytics.dota.utils.NotFoundException;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
@Slf4j
public class StatisticService {

    private final ProPlayerStatisticService proPlayerStatisticService;
    private final ProTeamStatisticService proTeamStatisticService;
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
        return activeByTeamId.stream().map(data -> wrapToProTeamPlayerHeroesStatistic(id, proPlayerStatisticService.findPlayerHeroesStatistic(data.getProPlayerId(), topCount))).toList();
    }

    public ProTeamPicksBansStatistic findProTeamPickBansStatistic(@NotBlank String proTeamId, @NotNull Integer topCount) {
        List<ProTeamPicksBansStatisticInfo> picksStatistic = proTeamStatisticService.findProTeamPickBansStatistic(proTeamId, true, topCount);
        List<ProTeamPicksBansStatisticInfo> bansStatistic = proTeamStatisticService.findProTeamPickBansStatistic(proTeamId, false, topCount);
        return wrapToProTeamPicksBansStatistic(picksStatistic, bansStatistic);
    }

    private ProTeamPlayerHeroesStatistic wrapToProTeamPlayerHeroesStatistic(String proTeamId, List<ProPlayerHeroStatInfo> proPlayerHeroStatInfo) {
        ProTeamPlayerHeroesStatistic result = new ProTeamPlayerHeroesStatistic();
        proPlayerHeroStatInfo.stream().findAny().ifPresent(data -> result.setProPlayerId(data.getProPlayerId()));
        result.setProTeamId(proTeamId);
        result.setHeroStatInfo(proPlayerHeroStatInfo);
        return result;
    }

    private ProTeamPicksBansStatistic wrapToProTeamPicksBansStatistic(List<ProTeamPicksBansStatisticInfo> picksStatistic, List<ProTeamPicksBansStatisticInfo> bansStatistic) {
        ProTeamPicksBansStatistic result = new ProTeamPicksBansStatistic();
        picksStatistic.stream().findAny().ifPresent(data -> fillDefaultProTeamPicksBansStatisticObject(result, data));
        bansStatistic.stream().findAny().ifPresent(data -> fillDefaultProTeamPicksBansStatisticObject(result, data));
        result.setPicksInfo(picksStatistic);
        result.setBansInfo(bansStatistic);
        return result;
    }

    private void fillDefaultProTeamPicksBansStatisticObject(@NotNull ProTeamPicksBansStatistic source, @NotNull ProTeamPicksBansStatisticInfo data) {
        source.setProTeamId(data.getProTeamId());
        source.setProTeamName(data.getProTeamName());
        source.setProTeamTag(data.getProTeamTag());
        source.setProTeamLogoUrl(data.getProTeamLogoUrl());
        source.setProTeamImageId(data.getProTeamImageId());
    }
}
