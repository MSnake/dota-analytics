package com.analytics.dota.service;

import com.analytics.dota.db.dao.ProPlayerStatisticRepository;
import com.analytics.dota.db.model.ProPlayerStatistic;
import com.analytics.dota.utils.NotFoundException;
import jakarta.validation.constraints.NotBlank;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
@Slf4j
public class ProPlayerStatisticService {

    private final ProPlayerStatisticRepository repository;

    public ProPlayerStatistic getById(@NotBlank String id) {
        return repository.findById(id).orElseThrow(() -> new NotFoundException("Not found pro player statistic for player with id = " + id));
    }
}
