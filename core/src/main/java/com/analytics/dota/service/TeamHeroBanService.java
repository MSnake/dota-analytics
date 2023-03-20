package com.analytics.dota.service;

import com.analytics.dota.db.dao.TeamHeroBanRepository;
import com.analytics.dota.db.model.TeamHeroBan;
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
public class TeamHeroBanService extends BaseEntityService {

    private final TeamHeroBanRepository repository;
    private final ModelUpdater updater;

    @Transactional
    public TeamHeroBan create(@NotNull TeamHeroBan data) {
        data.setCreateDate(LocalDateTime.now());
        data.setModifDate(LocalDateTime.now());
        log.debug("TeamHeroBanService::create {}", data);
        return repository.saveAndFlush(data);
    }

    @Transactional
    public TeamHeroBan update(@NotNull TeamHeroBan data) {
        TeamHeroBan founded = repository.getReferenceById(data.getId());
        validateFields(founded, data);
        updater.teamHeroBan(founded, data);
        log.debug("TeamHeroBanService::update {}", data);
        return repository.saveAndFlush(founded);
    }

    public TeamHeroBan getById(@NotBlank String id) {
        return repository.findById(id).orElseThrow(() -> new NotFoundException("Not found team hero bans by id = " + id));
    }

    public List<TeamHeroBan> findAll() {
        return repository.findAll();
    }

    public void remove(@NotBlank String id) {
        repository.deleteById(id);
    }

    public void validateFields(TeamHeroBan source, TeamHeroBan updated) {
    }
}
