package com.analytics.dota.controller;

import com.analytics.dota.db.model.MatchFormat;
import com.analytics.dota.mapper.MatchFormatModelMapper;
import com.analytics.dota.model.request.MatchFormatRequestDto;
import com.analytics.dota.model.response.MatchFormatResponseDto;
import com.analytics.dota.service.MatchFormatService;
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

import java.util.List;

import static java.util.stream.Collectors.toList;

/**
 * Контроллер для работы с сущностью "MatchFormat"
 */
@RestController
@RequiredArgsConstructor
@RequestMapping("/match/format")
@Tag(name = "MatchFormat", description = "API для работы со справочником форматов встреч")
public class MatchFormatController {
    private final MatchFormatService service;
    private final MatchFormatModelMapper mapper;

    @PostMapping(value = "/create", consumes = MediaType.APPLICATION_JSON_VALUE, produces = MediaType.APPLICATION_JSON_VALUE)
    @Operation(summary = "Создание информации о новом формате встречи")
    public MatchFormatResponseDto create(@Parameter(description = "информация о новом формате встречи", required = true) @RequestBody MatchFormatRequestDto data) {
        MatchFormat createData = mapper.matchFormatRequestDtoToMatchFormat(data);
        return mapper.matchFormatToMatchFormatResponseDto(service.create(createData));
    }

    @GetMapping(value = "/{id}", produces = MediaType.APPLICATION_JSON_VALUE)
    @Operation(summary = "Получение информации о формате встречи")
    public MatchFormatResponseDto findById(@Parameter(description = "идентификатор формата встречи", example = "5faff021-0f03-4667-9aea-e6d643705437", required = true) @PathVariable String id) {
        return mapper.matchFormatToMatchFormatResponseDto(service.getById(id));
    }

    @GetMapping(produces = MediaType.APPLICATION_JSON_VALUE)
    @Operation(summary = "Получение информации о форматах встреч")
    public List<MatchFormatResponseDto> findAll() {
        return service.findAll().stream().map(mapper::matchFormatToMatchFormatResponseDto).collect(toList());
    }
}
