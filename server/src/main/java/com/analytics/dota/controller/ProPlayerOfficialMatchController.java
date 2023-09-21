package com.analytics.dota.controller;

import com.analytics.dota.db.model.ProPlayerOfficialMatch;
import com.analytics.dota.mapper.ProPlayerOfficialMatchModelMapper;
import com.analytics.dota.model.request.ProPlayerOfficialMatchRequestDto;
import com.analytics.dota.model.response.ProPlayerOfficialMatchResponseDto;
import com.analytics.dota.service.ProPlayerOfficialMatchService;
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

/**
 * Контроллер для работы с сущностью "ProTeamOfficialMatch"
 */
@RestController
@RequiredArgsConstructor
@RequestMapping("/pro/player/official/match")
@Tag(name = "ProPlayerOfficialMatch", description = "API для работы с официальными матчами про игроков")
public class ProPlayerOfficialMatchController {
    private final ProPlayerOfficialMatchService service;
    private final ProPlayerOfficialMatchModelMapper mapper;

    @PostMapping(value = "/create", consumes = MediaType.APPLICATION_JSON_VALUE, produces = MediaType.APPLICATION_JSON_VALUE)
    @Operation(summary = "Создание информации о новом официальном матче про игрока")
    public ProPlayerOfficialMatchResponseDto create(@Parameter(description = "информация о новом официальном матче про игрока", required = true) @RequestBody ProPlayerOfficialMatchRequestDto data) {
        ProPlayerOfficialMatch createData = mapper.proPlayerOfficialMatchRequestDtoToProPlayerOfficialMatch(data);
        return mapper.proPlayerOfficialMatchToProPlayerOfficialMatchResponseDto(service.create(createData));
    }

    @GetMapping(value = "/{id}", produces = MediaType.APPLICATION_JSON_VALUE)
    @Operation(summary = "Получение информации об официальном матче про игрока")
    public ProPlayerOfficialMatchResponseDto findById(@Parameter(description = "идентификатор официального матча про игрока", example = "5faff021-0f03-4667-9aea-e6d643705437", required = true) @PathVariable String id) {
        return mapper.proPlayerOfficialMatchToProPlayerOfficialMatchResponseDto(service.getById(id));
    }

    @DeleteMapping(value = "/{id}", produces = MediaType.APPLICATION_JSON_VALUE)
    @Operation(summary = "Удаление информации об официальном матче про игрока")
    public void removeById(@Parameter(description = "идентификатор официального матча про игрока", example = "5faff021-0f03-4667-9aea-e6d643705437", required = true) @PathVariable String id) {
        service.remove(id);
    }
}
