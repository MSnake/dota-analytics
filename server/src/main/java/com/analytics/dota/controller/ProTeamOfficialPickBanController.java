package com.analytics.dota.controller;

import com.analytics.dota.db.model.ProTeamOfficialPickBan;
import com.analytics.dota.mapper.ModelMapper;
import com.analytics.dota.model.request.ProTeamOfficialPickBanRequestDto;
import com.analytics.dota.model.response.ProTeamOfficialPickBanResponseDto;
import com.analytics.dota.service.ProTeamOfficialPickBanService;
import com.analytics.dota.service.migrate.MigratePickBanDataService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * Контроллер для работы с сущностью "ProTeamOfficialPickBan"
 */
@RestController
@RequiredArgsConstructor
@RequestMapping("/pick-ban/")
@Tag(name = "ProTeamOfficialPickBanController", description = "API для работы с информацией о пиках/банах героев про команды в официальных матчах")
public class ProTeamOfficialPickBanController {
    private final ProTeamOfficialPickBanService service;
    private final MigratePickBanDataService migrateService;
    private final ModelMapper mapper;

    @PostMapping(value = "/create", consumes = MediaType.APPLICATION_JSON_VALUE, produces = MediaType.APPLICATION_JSON_VALUE)
    @Operation(summary = "Создание информации о пиках/банах героев команды")
    public ProTeamOfficialPickBanResponseDto create(@Parameter(description = "информация о пиках/банах", required = true) @RequestBody ProTeamOfficialPickBanRequestDto data) {
        ProTeamOfficialPickBan createData = mapper.proTeamOfficialPickBanRequestDtoToProTeamOfficialPickBan(data);
        return mapper.proTeamOfficialPickBanToProTeamOfficialPickBanResponseDto(service.create(createData));
    }

    @PostMapping(value = "/{id}/update", consumes = MediaType.APPLICATION_JSON_VALUE, produces = MediaType.APPLICATION_JSON_VALUE)
    @Operation(summary = "Обновление информации о встрече/матче")
    public ProTeamOfficialPickBanResponseDto create(@Parameter(description = "идентификатор пика/бана", example = "5faff021-0f03-4667-9aea-e6d643705437", required = true) @PathVariable String id,
                                                    @Parameter(description = "обновленная информация о пиках/банах", required = true) @RequestBody ProTeamOfficialPickBanRequestDto data) {
        ProTeamOfficialPickBan toUpdate = mapper.proTeamOfficialPickBanRequestDtoToProTeamOfficialPickBan(data);
        toUpdate.setId(id);
        return mapper.proTeamOfficialPickBanToProTeamOfficialPickBanResponseDto(service.update(toUpdate));
    }

    @GetMapping(value = "/{id}", produces = MediaType.APPLICATION_JSON_VALUE)
    @Operation(summary = "Получение информации о пике/бане героев команды")
    public ProTeamOfficialPickBanResponseDto findById(@Parameter(description = "идентификатор пикх/бана", example = "5faff021-0f03-4667-9aea-e6d643705437", required = true) @PathVariable String id) {
        return mapper.proTeamOfficialPickBanToProTeamOfficialPickBanResponseDto(service.findById(id));
    }

    @PostMapping(value = "/migrate", produces = MediaType.APPLICATION_JSON_VALUE)
    @Operation(summary = "Миграция данных из старой структуры данных в новую")
    public void migrateData() {
        migrateService.migrateData();
    }

}
