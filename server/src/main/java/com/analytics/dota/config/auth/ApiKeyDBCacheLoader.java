package com.analytics.dota.config.auth;

import com.analytics.dota.db.model.AuthApiKey;
import com.analytics.dota.service.auth.AuthApiKeyService;
import com.analytics.dota.utils.NotFoundException;
import com.github.benmanes.caffeine.cache.CacheLoader;
import jakarta.validation.constraints.NotBlank;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

import javax.annotation.Nonnull;
import java.time.LocalDate;

/**
 * Caffeine CacheLoader that checks the database for the api key if it not found in the cache.
 */
@Slf4j
@Component
public class ApiKeyDBCacheLoader implements CacheLoader<String, Boolean> {
    private final AuthApiKeyService authApiKeyService;

    public ApiKeyDBCacheLoader(AuthApiKeyService authApiKeyService) {
        this.authApiKeyService = authApiKeyService;
    }

    @Override
    public Boolean load(@Nonnull String key) {
        log.debug("Loading api key from database: [key: {}]", key);
        boolean result = false;
        try {
            AuthApiKey founded = authApiKeyService.getById(key);
            result = LocalDate.now().isBefore(founded.getExpireDate()) || LocalDate.now().isEqual(founded.getExpireDate());
        } catch (NotFoundException ex) {
            log.error(ex.getMessage());
        }
        return result;
    }
}
