package com.analytics.dota.service;

import com.analytics.dota.db.dao.ProTeamStatisticRepository;
import com.analytics.dota.db.model.ProTeamStatistic;
import com.analytics.dota.utils.NotFoundException;
import jakarta.validation.constraints.NotBlank;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
@Slf4j
public class ProTeamStatisticService {

    private final ProTeamStatisticRepository repository;

    public ProTeamStatistic getById(@NotBlank String id) {
        return repository.findById(id).orElseThrow(() -> new NotFoundException("Not found pro team statistic for team with id = " + id));
    }
}
