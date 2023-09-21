package com.analytics.dota.controller;

import com.analytics.dota.db.model.ProPlayer;
import com.analytics.dota.mapper.ProPlayerModelMapper;
import com.analytics.dota.model.request.ProPlayerRequestDto;
import com.analytics.dota.model.response.ProPlayerResponseDto;
import com.analytics.dota.service.ProPlayerService;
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

import static java.util.stream.Collectors.toList;

/**
 * Контроллер для работы с сущностью "ProPlayer"
 */
@RestController
@RequiredArgsConstructor
@RequestMapping("/pro/player")
@Tag(name = "ProPlayer", description = "API для работы со справочником про игроков")
public class ProPlayerController {
    private final ProPlayerService service;
    private final ProPlayerModelMapper mapper;

    @PostMapping(value = "/create", consumes = MediaType.APPLICATION_JSON_VALUE, produces = MediaType.APPLICATION_JSON_VALUE)
    @Operation(summary = "Создание информации о новом про игроке")
    public ProPlayerResponseDto create(@Parameter(description = "информация о новом про игроке", required = true) @RequestBody ProPlayerRequestDto data) {
        ProPlayer createData = mapper.proPlayerRequestDtoToProPlayer(data);
        return mapper.proPlayerToProPlayerResponseDto(service.create(createData));
    }

    @GetMapping(value = "/{id}", produces = MediaType.APPLICATION_JSON_VALUE)
    @Operation(summary = "Получение информации о про игроке")
    public ProPlayerResponseDto findById(@Parameter(description = "идентификатор про игрока", example = "5faff021-0f03-4667-9aea-e6d643705437", required = true) @PathVariable String id) {
        return mapper.proPlayerToProPlayerResponseDto(service.getById(id));
    }


    @GetMapping(produces = MediaType.APPLICATION_JSON_VALUE)
    @Operation(summary = "Получение информации о про игроках")
    public List<ProPlayerResponseDto> findAll() {
        return service.findAll().stream().map(mapper::proPlayerToProPlayerResponseDto).collect(toList());
    }

    @DeleteMapping(value = "/{id}", produces = MediaType.APPLICATION_JSON_VALUE)
    @Operation(summary = "Удаление информации о про игроке")
    public void removeById(@Parameter(description = "идентификатор про игрока", example = "5faff021-0f03-4667-9aea-e6d643705437", required = true) @PathVariable String id) {
        service.remove(id);
    }
}
