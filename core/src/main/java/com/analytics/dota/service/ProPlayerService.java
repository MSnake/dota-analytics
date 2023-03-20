package com.analytics.dota.service;

import com.analytics.dota.db.dao.ProPlayerRepository;
import com.analytics.dota.db.model.ProPlayer;
import com.analytics.dota.mapper.ModelUpdater;
import com.analytics.dota.utils.AnalyticsDotaException;
import com.analytics.dota.utils.NotFoundException;
import com.analytics.dota.utils.ValidationException;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
@Slf4j
public class ProPlayerService extends BaseEntityService {

    private final ProPlayerRepository repository;
    private final ModelUpdater updater;

    @Transactional
    public ProPlayer create(@NotNull ProPlayer data) {
        Optional<ProPlayer> founded = findByAccountId(data.getAccountId());
        if (founded.isPresent()) {
            throw new AnalyticsDotaException("Pro player with account id " + data.getAccountId() + " already created.");
        }
        data.setCreateDate(LocalDateTime.now());
        data.setModifDate(LocalDateTime.now());
        log.debug("ProPlayerService::create {}", data);
        return repository.saveAndFlush(data);
    }

    @Transactional
    public ProPlayer update(@NotNull ProPlayer data) {
        ProPlayer founded = repository.getReferenceById(data.getId());
        validateFields(founded, data);
        updater.proPlayer(founded, data);
        log.debug("ProPlayerService::update {}", data);
        return repository.saveAndFlush(founded);
    }

    public ProPlayer getById(@NotBlank String id) {
        return repository.findById(id).orElseThrow(() -> new NotFoundException("Not found pro player by id = " + id));
    }

    public Optional<ProPlayer> findByAccountId(@NotNull Integer accountId) {
        return repository.findByAccountId(accountId);
    }

    public Optional<ProPlayer> findBySteamId(@NotNull Integer steamId) {
        return repository.findBySteamId(steamId);
    }

    public List<ProPlayer> findAll() {
        return repository.findAll();
    }

    public void remove(@NotBlank String id) {
        repository.deleteById(id);
    }

    public void validateFields(ProPlayer source, ProPlayer updated) {
        if (source.getAccountId() != updated.getAccountId()) {
            throw new ValidationException("Account id can't be changed.");
        }
        if (source.getSteamId() != updated.getSteamId()) {
            throw new ValidationException("Steam id can't be changed.");
        }
    }
}
