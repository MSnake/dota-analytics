package com.analytics.dota.controller;

import com.analytics.dota.service.DataLogicService;
import com.analytics.dota.utils.AnalyticsDotaException;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import java.util.List;

/**
 * Контроллер для работы с данными
 */
@Slf4j
@RestController
@RequiredArgsConstructor
@RequestMapping("/data")
@Tag(name = "Data", description = "API для работы с данными")
public class DataController {

    private final DataLogicService dataLogicService;

    @PostMapping(value = "/remove/pro/team/{teamId}")
    @Operation(summary = "Удаление информации о команде")
    public void removeTeamData(@Parameter(description = "Идентификатор про команды", example = "5faff021-0f03-4667-9aea-e6d643705437", required = true) @PathVariable String teamId) {
        dataLogicService.removeTeamData(teamId);
    }

    @PostMapping(value = "/remove/pro/teams/file")
    @Operation(summary = "Удаление информации о командах по идентификаторам из файла")
    public void removeTeamDataFromFile(@Parameter(description = "файл", required = true) @RequestParam("file") MultipartFile file) {
        try {
            String fileContentRow = new String(file.getBytes(), StandardCharsets.UTF_8);
            List<String> dataToRemove = Arrays.stream(fileContentRow.split(",")).toList();
            dataToRemove.forEach(data -> {
                try {
                    dataLogicService.removeTeamData(data);
                } catch (Exception e) {
                    log.error(e.getMessage());
                }
            });
        } catch (IOException e) {
            throw new AnalyticsDotaException("Can't read file data", e);
        }
    }
}
