package com.analytics.dota.controller;


import com.analytics.dota.service.OpenDotaProcessingService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * Контроллер для работы с процессами по взаимодействию с opendota
 */
@RestController
@RequiredArgsConstructor
@RequestMapping("/opendota/processing")
@Tag(name = "OpenDotaProcessing", description = "API для работы с процессами по взаимодействию с opendota")
public class OpenDotaProcessingController {

    private final OpenDotaProcessingService processingService;

    @PostMapping(value = "/items/upload")
    @Operation(summary = "Загрузка информации о предметах в справочник предметов")
    public void uploadItems() {
        processingService.uploadItems();
    }

    @PostMapping(value = "/heroes/upload")
    @Operation(summary = "Загрузка информации о героях в справочник героев")
    public void uploadHeroes() {
        processingService.uploadHeroes();
    }

    @PostMapping(value = "/pro/teams/upload")
    @Operation(summary = "Загрузка информации о про командах")
    public void uploadTeams() {
        processingService.uploadTeams();
    }

    @PostMapping(value = "/pro/matches/upload")
    @Operation(summary = "Загрузка информации о про матчах")
    public void uploadProMatches() {
        processingService.uploadProMatches();
    }
}
