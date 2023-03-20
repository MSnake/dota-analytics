package com.analytics.dota.controller;

import com.analytics.dota.db.model.TeamHeroPick;
import com.analytics.dota.mapper.ModelMapper;
import com.analytics.dota.model.request.TeamHeroPickRequestDto;
import com.analytics.dota.model.response.TeamHeroPickResponseDto;
import com.analytics.dota.service.TeamHeroPickService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.*;

/**
 * Контроллер для работы с сущностью "TeamHeroPick"
 */
@RestController
@RequiredArgsConstructor
@RequestMapping("/team/hero/pick/")
@Tag(name = "TeamHeroPick", description = "API для работы с информацией о пиках героев команды")
public class TeamHeroPickController {
    private final TeamHeroPickService service;
    private final ModelMapper mapper;

    @PostMapping(value = "/create", consumes = MediaType.APPLICATION_JSON_VALUE, produces = MediaType.APPLICATION_JSON_VALUE)
    @Operation(summary = "Создание информации о пиках героев команды")
    public TeamHeroPickResponseDto create(@Parameter(description = "информация о пиках героев команды", required = true) @RequestBody TeamHeroPickRequestDto data) {
        TeamHeroPick createData = mapper.teamHeroPickRequestDtoToTeamHeroPick(data);
        return mapper.teamHeroPickToTeamHeroPickResponseDto(service.create(createData));
    }

    @GetMapping(value = "/{id}", produces = MediaType.APPLICATION_JSON_VALUE)
    @Operation(summary = "Получение информации о пиках героев команды")
    public TeamHeroPickResponseDto findById(@Parameter(description = "идентификатор пиков героев команды", example = "5faff021-0f03-4667-9aea-e6d643705437", required = true) @PathVariable String id) {
        return mapper.teamHeroPickToTeamHeroPickResponseDto(service.getById(id));
    }
}
