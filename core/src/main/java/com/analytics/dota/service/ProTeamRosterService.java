package com.analytics.dota.service;

import com.analytics.dota.db.dao.ProTeamRosterRepository;
import com.analytics.dota.db.model.ProTeamRoster;
import com.analytics.dota.mapper.ModelUpdater;
import com.analytics.dota.utils.NotFoundException;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
public class ProTeamRosterService extends BaseEntityService {

    private final ProTeamRosterRepository repository;
    private final ModelUpdater updater;

    @Transactional
    public ProTeamRoster create(@NotNull ProTeamRoster data) {
        data.setCreateDate(LocalDateTime.now());
        data.setModifDate(LocalDateTime.now());
        return repository.saveAndFlush(data);
    }

    @Transactional
    public ProTeamRoster update(@NotNull ProTeamRoster data) {
        ProTeamRoster founded = repository.getReferenceById(data.getId());
        updater.proTeamRoster(founded, data);
        return repository.saveAndFlush(founded);
    }

    public ProTeamRoster findById(@NotBlank String id) {
        return repository.findById(id).orElseThrow(() -> new NotFoundException("Not found pro team roster by id = " + id));
    }

    public void remove(@NotBlank String id) {
        repository.deleteById(id);
    }
}
