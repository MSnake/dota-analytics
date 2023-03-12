package com.analytics.dota.controller;

import com.analytics.dota.db.model.ProTeam;
import com.analytics.dota.mapper.ModelMapper;
import com.analytics.dota.model.request.ProTeamRequestDto;
import com.analytics.dota.model.response.ProTeamResponseDto;
import com.analytics.dota.service.ProTeamService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

/**
 * Контроллер для работы с сущностью "ProTeam"
 */
@RestController
@RequiredArgsConstructor
@RequestMapping("/pro/team")
@Tag(name = "ProTeam", description = "API для работы со справочником про команд")
public class ProTeamController {
    private final ProTeamService service;
    private final ModelMapper mapper;

    @PostMapping(value = "/create", consumes = MediaType.APPLICATION_JSON_VALUE, produces = MediaType.APPLICATION_JSON_VALUE)
    @Operation(summary = "Создание информации о новой про команде")
    public ProTeamResponseDto create(@Parameter(description = "информация о новой про команде", required = true) @RequestBody ProTeamRequestDto data) {
        ProTeam createData = mapper.proTeamRequestDtoToProTeam(data);
        return mapper.proTeamToProTeamResponseDto(service.create(createData));
    }

    @GetMapping(value = "/{id}", produces = MediaType.APPLICATION_JSON_VALUE)
    @Operation(summary = "Получение информации о про команде")
    public ProTeamResponseDto findById(@Parameter(description = "идентификатор про команды", example = "5faff021-0f03-4667-9aea-e6d643705437", required = true) @PathVariable String id) {
        return mapper.proTeamToProTeamResponseDto(service.findById(id));
    }


    @GetMapping(produces = MediaType.APPLICATION_JSON_VALUE)
    @Operation(summary = "Получение информации о про командах")
    public List<ProTeamResponseDto> findAll() {
        return service.findAll().stream().map(data -> mapper.proTeamToProTeamResponseDto(data)).collect(Collectors.toList());
    }

    @DeleteMapping(value = "/{id}", produces = MediaType.APPLICATION_JSON_VALUE)
    @Operation(summary = "Удаление информации о про команде")
    public void removeById(@Parameter(description = "идентификатор про команды", example = "5faff021-0f03-4667-9aea-e6d643705437", required = true) @PathVariable String id) {
        service.remove(id);
    }
}
