package com.analytics.dota.service.auth;

import com.analytics.dota.db.dao.auth.AuthApiKeyRepository;
import com.analytics.dota.db.model.auth.AuthApiKey;
import com.analytics.dota.mapper.updater.ModelUpdater;
import com.analytics.dota.service.BaseEntityService;
import com.analytics.dota.utils.NotFoundException;
import com.analytics.dota.utils.ValidationException;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Objects;

@Service
@RequiredArgsConstructor
@Slf4j
public class AuthApiKeyService extends BaseEntityService {

    private final AuthApiKeyRepository repository;
    private final ModelUpdater updater;

    @Transactional
    public AuthApiKey create(@NotNull AuthApiKey data) {
        if (Objects.isNull(data.getExpireDate())) {
            throw new ValidationException("Expire date for api key is empty.");
        }
        if (LocalDate.now().isAfter(data.getExpireDate())) {
            throw new ValidationException("Expire date can't be less than current date.");
        }
        data.setCreateDate(LocalDateTime.now());
        data.setModifDate(LocalDateTime.now());
        log.debug("AuthApiKeyService::create {}", data);
        return repository.saveAndFlush(data);
    }

    @Transactional
    public AuthApiKey update(@NotNull AuthApiKey data) {
        AuthApiKey founded = repository.getReferenceById(data.getId());
        updater.authApiKey(founded, data);
        log.debug("AuthApiKeyService::update {}", data);
        return repository.saveAndFlush(founded);
    }

    public AuthApiKey getById(@NotBlank String id) {
        return repository.findById(id).orElseThrow(() -> new NotFoundException("Not found api key by id = " + id));
    }

    public List<AuthApiKey> findAll() {
        return repository.findAll();
    }

    public boolean isAliveApiKey(@NotBlank String id) {
        return repository.isAliveApiKey(id);
    }

    public void remove(@NotBlank String id) {
        repository.deleteById(id);
    }
}
