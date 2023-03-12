package com.analytics.dota.service;

import com.analytics.dota.db.dao.ProTeamOfficialMatchRepository;
import com.analytics.dota.db.dao.ProTeamRepository;
import com.analytics.dota.db.model.ProTeam;
import com.analytics.dota.db.model.ProTeamOfficialMatch;
import com.analytics.dota.mapper.ModelUpdater;
import com.analytics.dota.utils.NotFoundException;
import jakarta.validation.constraints.NotBlank;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class ProTeamOfficialMatchService extends BaseEntityService {

    private final ProTeamOfficialMatchRepository repository;
    private final ModelUpdater updater;

    public ProTeamOfficialMatch create(ProTeamOfficialMatch data) {
        data.setCreateDate(LocalDateTime.now());
        data.setModifDate(LocalDateTime.now());
        return repository.saveAndFlush(data);
    }

    public ProTeamOfficialMatch update(ProTeamOfficialMatch data) {
        ProTeamOfficialMatch founded = repository.getReferenceById(data.getId());
        updater.proTeamOfficialMatch(founded, data);
        return repository.saveAndFlush(founded);
    }

    public ProTeamOfficialMatch findById(@NotBlank String id) {
        return repository.findById(id).orElseThrow(() -> new NotFoundException("Not found pro team official match by id = " + id));
    }

    public void remove(@NotBlank String id) {
        repository.deleteById(id);
    }
}
