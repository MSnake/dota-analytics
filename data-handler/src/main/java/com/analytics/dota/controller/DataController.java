package com.analytics.dota.controller;

import com.analytics.dota.model.ProcessingDataType;
import com.analytics.dota.model.opendota.ProMatchInfo;
import com.analytics.dota.model.response.LastUploadMatchIdResponseDto;
import com.analytics.dota.service.OpenDotaDataProcessing;
import com.analytics.dota.service.OpenDotaDataProcessingManager;
import com.analytics.dota.service.upload.ProMatchesProcessingService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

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

    private final OpenDotaDataProcessingManager processingManager;
    private final ProMatchesProcessingService proMatchesProcessingService;

    @PostMapping(value = "/process/{type}")
    @Operation(summary = "Запуск заданного процесса по обаботке данных из opendota")
    public void process(@Parameter(description = "Тип запускаемого обработчика", example = "ITEMS", required = true) @PathVariable ProcessingDataType type) {
        OpenDotaDataProcessing openDotaDataProcessing = processingManager.getOpenDotaDataProcessing(type);
        openDotaDataProcessing.execute();
    }

    @PostMapping(value = "/upload/pro/matches/less/{matchId}")
    @Operation(summary = "Запуск загрузки данных о про матчах из opendota идентификатор которых меньше заданного")
    public LastUploadMatchIdResponseDto uploadMatchesLessThanMatchId(@Parameter(description = "Идентификатор матча", example = "48254785", required = true) @PathVariable Long matchId) {
        List<ProMatchInfo> uploaded = proMatchesProcessingService.uploadMatchesLessThanMatchId(matchId);
        Long lastUploadMatchId = uploaded.stream().map(ProMatchInfo::getMatchId).min(Long::compareTo).orElse(Long.MIN_VALUE);
        return new LastUploadMatchIdResponseDto(lastUploadMatchId);
    }
}
