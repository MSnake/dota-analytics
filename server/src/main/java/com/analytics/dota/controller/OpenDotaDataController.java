package com.analytics.dota.controller;


import com.analytics.dota.model.ProcessingDataType;
import com.analytics.dota.service.processing.OpenDotaDataProcessing;
import com.analytics.dota.service.processing.OpenDotaDataProcessingManager;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * Контроллер для работы с процессами по взаимодействию с opendota
 */
@RestController
@RequiredArgsConstructor
@RequestMapping("/data/opendota")
@Tag(name = "OpenDotaProcessing", description = "API для работы с процессами по взаимодействию с opendota")
public class OpenDotaDataController {

    private final OpenDotaDataProcessingManager processingManager;

    @PostMapping(value = "/process/{type}")
    @Operation(summary = "Запуск заданного процесса по обаботке данных из opendota")
    public void process(@Parameter(description = "Тип запускаемого обработчика", example = "ITEMS", required = true) @PathVariable ProcessingDataType type) {
        OpenDotaDataProcessing openDotaDataProcessing = processingManager.getOpenDotaDataProcessing(type);
        openDotaDataProcessing.execute();
    }
}
