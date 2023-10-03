package com.analytics.dota.auth.apikey;

import com.analytics.dota.utils.exceptions.DotaAnalyticAuthenticationException;
import com.github.benmanes.caffeine.cache.Caffeine;
import com.github.benmanes.caffeine.cache.LoadingCache;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.AuthenticationException;
import org.springframework.stereotype.Component;
import org.springframework.util.StringUtils;

import java.util.concurrent.TimeUnit;

/**
 * Handles authenticating api keys against the database.
 */
@Slf4j
@Component
public class ApiKeyAuthManager implements AuthenticationManager {
    private final LoadingCache<String, Boolean> keys;

    public ApiKeyAuthManager(ApiKeyDBCacheLoader apiKeyDBCacheLoader) {
        this.keys = Caffeine.newBuilder()
                .expireAfterAccess(1, TimeUnit.HOURS)
                .build(apiKeyDBCacheLoader);
    }

    @Override
    public Authentication authenticate(Authentication authentication) throws AuthenticationException {
        String principal = (String) authentication.getPrincipal();
        if (!StringUtils.hasText(principal)) {
            throw new DotaAnalyticAuthenticationException("The API key was undefined.");
        }
        if (Boolean.FALSE.equals(keys.get(principal))) {
            throw new DotaAnalyticAuthenticationException("The API key was not found or not the expected value.");
        } else {
            authentication.setAuthenticated(true);
            return authentication;
        }
    }
}