package com.analytics.dota.service;

import com.analytics.dota.db.dao.ProTeamRepository;
import com.analytics.dota.db.model.ProTeam;
import com.analytics.dota.mapper.ModelUpdater;
import com.analytics.dota.utils.NotFoundException;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class ProTeamService extends BaseEntityService {

    private final ProTeamRepository repository;
    private final ModelUpdater updater;

    public ProTeam create(ProTeam data) {
        ProTeam result;
        Optional<ProTeam> founded = findByTeamId(data.getTeamId());
        if (founded.isPresent()) {
            data.setId(founded.get().getId());
            data.setModifDate(LocalDateTime.now());
            result = update(data);
        } else {
            data.setCreateDate(LocalDateTime.now());
            data.setModifDate(LocalDateTime.now());
            result = repository.saveAndFlush(data);
        }
        return result;
    }

    public ProTeam update(ProTeam data) {
        ProTeam founded = repository.getReferenceById(data.getId());
        updater.proTeam(founded, data);
        return repository.saveAndFlush(founded);
    }

    public ProTeam findById(@NotBlank String id) {
        return repository.findById(id).orElseThrow(() -> new NotFoundException("Not found pro team by id = " + id));
    }

    public Optional<ProTeam> findByTeamId(@NotNull Integer id) {
        return repository.findByTeamId(id);
    }

    public List<ProTeam> findAll() {
        return repository.findAll();
    }

    public void remove(@NotBlank String id) {
        repository.deleteById(id);
    }
}
