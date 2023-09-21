package com.analytics.dota.controller;

import com.analytics.dota.db.model.ProTeamRoster;
import com.analytics.dota.mapper.ProTeamRosterModelMapper;
import com.analytics.dota.model.request.ProTeamRosterRequestDto;
import com.analytics.dota.model.response.ProTeamRosterResponseDto;
import com.analytics.dota.service.ProTeamRosterService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

/**
 * Контроллер для работы с сущностью "ProTeamRoster"
 */
@RestController
@RequiredArgsConstructor
@RequestMapping("/pro/team/roster")
@Tag(name = "ProTeamRoster", description = "API для работы с составом про команд")
public class ProTeamRosterController {
    private final ProTeamRosterService service;
    private final ProTeamRosterModelMapper mapper;

    @PostMapping(value = "/create", consumes = MediaType.APPLICATION_JSON_VALUE, produces = MediaType.APPLICATION_JSON_VALUE)
    @Operation(summary = "Создание информации о новом участнике про команды")
    public ProTeamRosterResponseDto create(@Parameter(description = "информация о новом участнике про команды", required = true) @RequestBody ProTeamRosterRequestDto data) {
        ProTeamRoster createData = mapper.proTeamRosterRequestDtoToProTeamRoster(data);
        return mapper.proTeamRosterToProTeamRosterResponseDto(service.create(createData));
    }

    @GetMapping(value = "/team/{id}", produces = MediaType.APPLICATION_JSON_VALUE)
    @Operation(summary = "Получение информации о составе про команды")
    public List<ProTeamRosterResponseDto> findARosterByTeamId(@Parameter(description = "идентификатор про команды", example = "5faff021-0f03-4667-9aea-e6d643705437", required = true) @PathVariable String id) {
        return service.findActiveByTeamId(id).stream().map(mapper::proTeamRosterToProTeamRosterResponseDto).toList();
    }

    @GetMapping(value = "/{id}", produces = MediaType.APPLICATION_JSON_VALUE)
    @Operation(summary = "Получение информации об участнике про команды")
    public ProTeamRosterResponseDto findById(@Parameter(description = "идентификатор участника про команды", example = "5faff021-0f03-4667-9aea-e6d643705437", required = true) @PathVariable String id) {
        return mapper.proTeamRosterToProTeamRosterResponseDto(service.findById(id));
    }

    @DeleteMapping(value = "/{id}", produces = MediaType.APPLICATION_JSON_VALUE)
    @Operation(summary = "Удаление информации об участнике про команды")
    public void removeById(@Parameter(description = "идентификатор участника про команды", example = "5faff021-0f03-4667-9aea-e6d643705437", required = true) @PathVariable String id) {
        service.remove(id);
    }
}
