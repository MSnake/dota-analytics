package com.analytics.dota.service;

import com.analytics.dota.db.dao.ProTeamRepository;
import com.analytics.dota.db.model.ProTeam;
import com.analytics.dota.mapper.ModelUpdater;
import com.analytics.dota.utils.NotFoundException;
import jakarta.validation.constraints.NotBlank;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class ProTeamService extends BaseEntityService {

    private final ProTeamRepository repository;
    private final ModelUpdater updater;

    public ProTeam create(ProTeam data) {
        data.setCreateDate(LocalDateTime.now());
        data.setModifDate(LocalDateTime.now());
        return repository.saveAndFlush(data);
    }

    public ProTeam update(ProTeam data) {
        ProTeam founded = repository.getReferenceById(data.getId());
        updater.proTeam(founded, data);
        return repository.saveAndFlush(founded);
    }

    public ProTeam findById(@NotBlank String id) {
        return repository.findById(id).orElseThrow(() -> new NotFoundException("Not found pro team by id = " + id));
    }

    public List<ProTeam> findAll() {
        return repository.findAll();
    }

    public void remove(@NotBlank String id) {
        repository.deleteById(id);
    }
}
