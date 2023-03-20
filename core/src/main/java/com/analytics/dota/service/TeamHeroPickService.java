package com.analytics.dota.service;

import com.analytics.dota.db.dao.TeamHeroPickRepository;
import com.analytics.dota.db.model.TeamHeroPick;
import com.analytics.dota.mapper.ModelUpdater;
import com.analytics.dota.utils.NotFoundException;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
@Slf4j
public class TeamHeroPickService extends BaseEntityService {

    private final TeamHeroPickRepository repository;
    private final ModelUpdater updater;

    @Transactional
    public TeamHeroPick create(@NotNull TeamHeroPick data) {
        data.setCreateDate(LocalDateTime.now());
        data.setModifDate(LocalDateTime.now());
        log.debug("TeamHeroPickService::create {}", data);
        return repository.saveAndFlush(data);
    }

    @Transactional
    public TeamHeroPick update(@NotNull TeamHeroPick data) {
        TeamHeroPick founded = repository.getReferenceById(data.getId());
        validateFields(founded, data);
        updater.teamHeroPick(founded, data);
        log.debug("TeamHeroPickService::update {}", data);
        return repository.saveAndFlush(founded);
    }

    public TeamHeroPick getById(@NotBlank String id) {
        return repository.findById(id).orElseThrow(() -> new NotFoundException("Not found hero picks by id = " + id));
    }

    public List<TeamHeroPick> findAll() {
        return repository.findAll();
    }

    public void remove(@NotBlank String id) {
        repository.deleteById(id);
    }

    public void validateFields(TeamHeroPick source, TeamHeroPick updated) {
    }
}
