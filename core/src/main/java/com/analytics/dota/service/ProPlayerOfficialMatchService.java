package com.analytics.dota.service;

import com.analytics.dota.db.dao.ProPlayerOfficialMatchRepository;
import com.analytics.dota.db.model.ProPlayerOfficialMatch;
import com.analytics.dota.mapper.ModelUpdater;
import com.analytics.dota.utils.NotFoundException;
import jakarta.validation.constraints.NotBlank;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
public class ProPlayerOfficialMatchService extends BaseEntityService {

    private final ProPlayerOfficialMatchRepository repository;
    private final ModelUpdater updater;

    public ProPlayerOfficialMatch create(ProPlayerOfficialMatch data) {
        data.setCreateDate(LocalDateTime.now());
        data.setModifDate(LocalDateTime.now());
        return repository.saveAndFlush(data);
    }

    public ProPlayerOfficialMatch update(ProPlayerOfficialMatch data) {
        ProPlayerOfficialMatch founded = repository.getReferenceById(data.getId());
        updater.proPlayerOfficialMatch(founded, data);
        return repository.saveAndFlush(founded);
    }

    public ProPlayerOfficialMatch findById(@NotBlank String id) {
        return repository.findById(id).orElseThrow(() -> new NotFoundException("Not found pro player official match by id = " + id));
    }

    public void remove(@NotBlank String id) {
        repository.deleteById(id);
    }
}
