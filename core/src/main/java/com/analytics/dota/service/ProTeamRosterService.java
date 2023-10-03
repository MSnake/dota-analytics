package com.analytics.dota.service;

import com.analytics.dota.db.dao.ProTeamRosterRepository;
import com.analytics.dota.db.model.ProTeamRoster;
import com.analytics.dota.mapper.updater.ModelUpdater;
import com.analytics.dota.utils.NotFoundException;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Objects;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class ProTeamRosterService extends BaseEntityService {

    private final ProTeamRosterRepository repository;
    private final ModelUpdater updater;

    @Transactional
    public ProTeamRoster create(@NotNull ProTeamRoster data) {
        if (Objects.isNull(data.getStartDate())) {
            data.setStartDate(LocalDateTime.now());
        }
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

    public ProTeamRoster getById(@NotBlank String id) {
        return repository.findById(id).orElseThrow(() -> new NotFoundException("Not found pro team roster by id = " + id));
    }

    public Optional<ProTeamRoster> findByProTeamIdAndProPlayerId(@NotBlank String teamId, @NotBlank String playerId) {
        return repository.findByProTeamIdAndProPlayerId(teamId, playerId);
    }

    public void remove(@NotBlank String id) {
        repository.deleteById(id);
    }

    public List<ProTeamRoster> findActiveByTeamId(@NotBlank String id) {
        return repository.findByProTeamIdAndActiveMember(id, true);
    }

    public List<ProTeamRoster> findByTeamId(@NotBlank String id) {
        return repository.findByProTeamId(id);
    }

    public List<ProTeamRoster> findByPlayerIds(@NotNull List<String> ids) {
        return repository.findByProPlayerIdIn(ids);
    }
}
