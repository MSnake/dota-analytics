package com.analytics.dota.service;

import com.analytics.dota.db.dao.ProPlayerStatisticRepository;
import com.analytics.dota.db.model.ProPlayerStatistic;
import com.analytics.dota.db.model.query.ProPlayerHeroStatInfo;
import com.analytics.dota.mapper.ResultSetModelMapper;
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
public class ProPlayerStatisticService {

    private final ProPlayerStatisticRepository repository;
    private final ResultSetModelMapper resultSetModelMapper;

    public ProPlayerStatistic getById(@NotBlank String id) {
        return repository.findById(id).orElseThrow(() -> new NotFoundException("Not found pro player statistic for player with id = " + id));
    }

    public List<ProPlayerHeroStatInfo> findPlayerHeroesStatistic(@NotBlank String playerId, @NotNull Integer topCount) {
        return repository.findPlayerHeroesStatistic(playerId, topCount).stream()
                .map(resultSetModelMapper::proPlayerHeroStatInfoRSToProPlayerHeroStatInfo)
                .toList();
    }
}
