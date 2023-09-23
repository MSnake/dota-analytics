package com.analytics.dota.service;

import com.analytics.dota.db.dao.ProPlayerRepository;
import com.analytics.dota.db.model.ProPlayer;
import com.analytics.dota.mapper.updater.ModelUpdater;
import com.analytics.dota.service.file.FileService;
import com.analytics.dota.utils.AnalyticsDotaException;
import com.analytics.dota.utils.NotFoundException;
import com.analytics.dota.utils.ValidationException;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.StringUtils;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
@Slf4j
public class ProPlayerService extends BaseEntityService {

    private final ProPlayerRepository repository;
    private final FileService fileService;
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
        if (StringUtils.hasText(founded.getImageId()) && !founded.getImageId().equalsIgnoreCase(data.getImageId())) {
            fileService.remove(founded.getImageId());
        }
        updater.proPlayer(founded, data);
        log.debug("ProPlayerService::update {}", data);
        return repository.saveAndFlush(founded);
    }

    public ProPlayer getById(@NotBlank String id) {
        return repository.findById(id).orElseThrow(() -> new NotFoundException("Not found pro player by id = " + id));
    }

    public Optional<ProPlayer> findByAccountId(@NotNull Long accountId) {
        return repository.findByAccountId(accountId);
    }

    public Optional<ProPlayer> findBySteamId(@NotNull Long steamId) {
        return repository.findBySteamId(steamId);
    }

    public List<ProPlayer> findAll() {
        return repository.findAll();
    }

    public void remove(@NotBlank String id) {
        ProPlayer founded = getById(id);
        if (StringUtils.hasText(founded.getImageId())) {
            fileService.remove(founded.getImageId());
        }
        repository.deleteById(id);
    }

    public void validateFields(ProPlayer source, ProPlayer updated) {
        if (source.getAccountId().longValue() != updated.getAccountId().longValue()) {
            throw new ValidationException("Account id can't be changed.");
        }
    }
}
