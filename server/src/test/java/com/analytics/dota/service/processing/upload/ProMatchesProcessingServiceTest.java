package com.analytics.dota.service.processing.upload;

import org.junit.Test;
import org.junit.runner.RunWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.context.junit4.SpringRunner;

@RunWith(SpringRunner.class)
@SpringBootTest
@ActiveProfiles(profiles = "local")
public class ProMatchesProcessingServiceTest {

    @Autowired
    private ProMatchesProcessingService service;

    @Test
    public void execute() {
        service.execute();
    }
}