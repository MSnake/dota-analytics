package com.analytics.dota.service;

import com.analytics.dota.db.dao.ProPlayerRepository;
import com.analytics.dota.db.model.ProPlayer;
import com.analytics.dota.mapper.ModelUpdater;
import com.analytics.dota.utils.NotFoundException;
import jakarta.validation.constraints.NotBlank;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class ProPlayerService extends BaseEntityService {

    private final ProPlayerRepository repository;
    private final ModelUpdater updater;

    public ProPlayer create(ProPlayer data) {
        data.setCreateDate(LocalDateTime.now());
        data.setModifDate(LocalDateTime.now());
        return repository.saveAndFlush(data);
    }

    public ProPlayer update(ProPlayer data) {
        ProPlayer founded = repository.getReferenceById(data.getId());
        updater.proPlayer(founded, data);
        return repository.saveAndFlush(founded);
    }

    public ProPlayer findById(@NotBlank String id) {
        return repository.findById(id).orElseThrow(() -> new NotFoundException("Not found pro player by id = " + id));
    }

    public List<ProPlayer> findAll() {
        return repository.findAll();
    }

    public void remove(@NotBlank String id) {
        repository.deleteById(id);
    }
}
