package com.analytics.dota.service.migrate;

import org.junit.jupiter.api.Test;
import org.junit.runner.RunWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.context.junit4.SpringRunner;

@RunWith(SpringRunner.class)
@SpringBootTest
@ActiveProfiles(profiles = "dev")
class MigratePickBanDataServiceTest {

    @Autowired
    private MigratePickBanDataService service;

    @Test
    void migrateData() {
        service.migrateData();
    }
}