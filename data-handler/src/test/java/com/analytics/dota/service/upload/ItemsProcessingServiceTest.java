package com.analytics.dota.service.upload;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;

@SpringBootTest
@ActiveProfiles(profiles = "local")
public class ItemsProcessingServiceTest {

    @Autowired
    private ItemsProcessingService service;

    @Test
    public void execute() {
        service.execute();
    }
}