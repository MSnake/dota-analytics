package com.analytics.dota.controller;

import com.analytics.dota.db.model.ProTeamOfficialMatch;
import com.analytics.dota.mapper.ProTeamOfficialMatchModelMapper;
import com.analytics.dota.model.request.ProTeamOfficialMatchRequestDto;
import com.analytics.dota.model.response.ProTeamOfficialMatchResponseDto;
import com.analytics.dota.service.ProTeamOfficialMatchService;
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
@RequestMapping("/pro/team/official/match")
@Tag(name = "ProTeamOfficialMatch", description = "API для работы с официальными матчами про команд")
public class ProTeamOfficialMatchController {
    private final ProTeamOfficialMatchService service;
    private final ProTeamOfficialMatchModelMapper mapper;

    @PostMapping(value = "/create", consumes = MediaType.APPLICATION_JSON_VALUE, produces = MediaType.APPLICATION_JSON_VALUE)
    @Operation(summary = "Создание информации о новом официальном матче про команд")
    public ProTeamOfficialMatchResponseDto create(@Parameter(description = "информация о новом официальном матче про команд", required = true) @RequestBody ProTeamOfficialMatchRequestDto data) {
        ProTeamOfficialMatch createData = mapper.proTeamOfficialMatchRequestDtoToProTeamOfficialMatch(data);
        return mapper.proTeamOfficialMatchToProTeamOfficialMatchResponseDto(service.create(createData));
    }

    @GetMapping(value = "/{id}", produces = MediaType.APPLICATION_JSON_VALUE)
    @Operation(summary = "Получение информации об официальном матче про команд")
    public ProTeamOfficialMatchResponseDto findById(@Parameter(description = "идентификатор официального матча про команд", example = "5faff021-0f03-4667-9aea-e6d643705437", required = true) @PathVariable String id) {
        return mapper.proTeamOfficialMatchToProTeamOfficialMatchResponseDto(service.findById(id));
    }

    @DeleteMapping(value = "/{id}", produces = MediaType.APPLICATION_JSON_VALUE)
    @Operation(summary = "Удаление информации об официальном матче про команд")
    public void removeById(@Parameter(description = "идентификатор официального матча про команд", example = "5faff021-0f03-4667-9aea-e6d643705437", required = true) @PathVariable String id) {
        service.remove(id);
    }
}
