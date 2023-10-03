package com.analytics.dota.service.processing;

import lombok.extern.slf4j.Slf4j;
import org.junit.jupiter.api.Test;
import org.junit.runner.RunWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.context.junit4.SpringRunner;

import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;

@RunWith(SpringRunner.class)
@SpringBootTest
@ActiveProfiles(profiles = "dev")
@Slf4j
class DataLogicServiceTest {

    @Autowired
    private DataLogicService service;


    @Test
    void removeTeamData() {
        service.removeTeamData("ac170001-899c-1b28-8189-9cef6eea1928");
    }

    @Test
    void removeTeamDataList() throws IOException {
        InputStream inStream = getClass().getClassLoader().getResourceAsStream("teams_to_remove.ids");
        String data = new String(Objects.requireNonNull(inStream).readAllBytes(), StandardCharsets.UTF_8);
        List<String> dataToRemove = Arrays.stream(data.split(",")).toList();
        for (String id : dataToRemove) {
            try {
                service.removeTeamData(id);
            } catch (Exception e) {
                log.error(e.getMessage());
            }
        }
    }

    @Test
    void removeTeamDataDuplicatesList() throws IOException {
        InputStream inStream = getClass().getClassLoader().getResourceAsStream("teams_to_remove_duplicates.ids");
        String data = new String(Objects.requireNonNull(inStream).readAllBytes(), StandardCharsets.UTF_8);
        List<String> dataToRemove = Arrays.stream(data.split(",")).toList();
        for (String id : dataToRemove) {
            try {
                service.removeTeamData(id);
            } catch (Exception e) {
                log.error(e.getMessage());
            }
        }
    }
}