package com.analytics.dota.controller;

import com.analytics.dota.db.model.TeamHeroBan;
import com.analytics.dota.mapper.ModelMapper;
import com.analytics.dota.model.request.TeamHeroBanRequestDto;
import com.analytics.dota.model.response.TeamHeroBanResponseDto;
import com.analytics.dota.service.TeamHeroBanService;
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
 * Контроллер для работы с сущностью "TeamHeroBan"
 */
@RestController
@RequiredArgsConstructor
@RequestMapping("/team/hero/ban/")
@Tag(name = "TeamHeroBan", description = "API для работы с информацией о банах героев команды")
public class TeamHeroBanController {
    private final TeamHeroBanService service;
    private final ModelMapper mapper;

    @PostMapping(value = "/create", consumes = MediaType.APPLICATION_JSON_VALUE, produces = MediaType.APPLICATION_JSON_VALUE)
    @Operation(summary = "Создание информации о банах героев команды")
    public TeamHeroBanResponseDto create(@Parameter(description = "информация о банах героев команды", required = true) @RequestBody TeamHeroBanRequestDto data) {
        TeamHeroBan createData = mapper.teamHeroBanRequestDtoToTeamHeroBan(data);
        return mapper.teamHeroBanToTeamHeroBanResponseDto(service.create(createData));
    }

    @GetMapping(value = "/{id}", produces = MediaType.APPLICATION_JSON_VALUE)
    @Operation(summary = "Получение информации о банах героев команды")
    public TeamHeroBanResponseDto findById(@Parameter(description = "идентификатор банов героев команды", example = "5faff021-0f03-4667-9aea-e6d643705437", required = true) @PathVariable String id) {
        return mapper.teamHeroBanToTeamHeroBanResponseDto(service.getById(id));
    }
}
