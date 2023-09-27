package com.analytics.dota.controller;

import com.analytics.dota.db.model.ProTeam;
import com.analytics.dota.mapper.ProTeamModelMapper;
import com.analytics.dota.model.request.ProTeamRequestDto;
import com.analytics.dota.model.response.ProTeamResponseDto;
import com.analytics.dota.service.ProTeamService;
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

import java.util.Comparator;
import java.util.List;
import java.util.Objects;

import static java.util.stream.Collectors.toList;

/**
 * Контроллер для работы с сущностью "ProTeam"
 */
@RestController
@RequiredArgsConstructor
@RequestMapping("/pro/team")
@Tag(name = "ProTeam", description = "API для работы со справочником про команд")
public class ProTeamController {
    private final ProTeamService service;
    private final ProTeamModelMapper mapper;

    @PostMapping(value = "/create", consumes = MediaType.APPLICATION_JSON_VALUE, produces = MediaType.APPLICATION_JSON_VALUE)
    @Operation(summary = "Создание информации о новой про команде")
    public ProTeamResponseDto create(@Parameter(description = "информация о новой про команде", required = true) @RequestBody ProTeamRequestDto data) {
        ProTeam createData = mapper.proTeamRequestDtoToProTeam(data);
        return mapper.proTeamToProTeamResponseDto(service.create(createData));
    }

    @GetMapping(value = "/{id}", produces = MediaType.APPLICATION_JSON_VALUE)
    @Operation(summary = "Получение информации о про команде")
    public ProTeamResponseDto getById(@Parameter(description = "идентификатор про команды", example = "5faff021-0f03-4667-9aea-e6d643705437", required = true) @PathVariable String id) {
        return mapper.proTeamToProTeamResponseDto(service.getById(id));
    }

    @GetMapping(produces = MediaType.APPLICATION_JSON_VALUE)
    @Operation(summary = "Получение информации о про командах")
    public List<ProTeamResponseDto> findAll() {
        return service.findAll().stream()
                .map(mapper::proTeamToProTeamResponseDto)
                .filter(data -> Objects.nonNull(data.getRating()))
                .sorted(Comparator.comparing(ProTeamResponseDto::getRating).reversed())
                .collect(toList());
    }

    @DeleteMapping(value = "/{id}", produces = MediaType.APPLICATION_JSON_VALUE)
    @Operation(summary = "Удаление информации о про команде")
    public void removeById(@Parameter(description = "идентификатор про команды", example = "5faff021-0f03-4667-9aea-e6d643705437", required = true) @PathVariable String id) {
        service.remove(id);
    }
}
