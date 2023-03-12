package com.analytics.dota.service;

import java.util.UUID;

public abstract class BaseEntityService {

    protected String generateId() {
        return UUID.randomUUID().toString();
    }
}
