package com.analytics.dota.controller;

import com.analytics.dota.db.model.Hero;
import com.analytics.dota.mapper.HeroModelMapper;
import com.analytics.dota.model.request.HeroRequestDto;
import com.analytics.dota.model.response.HeroResponseDto;
import com.analytics.dota.service.HeroService;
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
 * Контроллер для работы с сущностью "Hero"
 */
@RestController
@RequiredArgsConstructor
@RequestMapping("/hero")
@Tag(name = "Hero", description = "API для работы со справочником героев")
public class HeroController {
    private final HeroService service;
    private final HeroModelMapper mapper;

    @PostMapping(value = "/create", consumes = MediaType.APPLICATION_JSON_VALUE, produces = MediaType.APPLICATION_JSON_VALUE)
    @Operation(summary = "Создание информации о новом герое")
    public HeroResponseDto create(@Parameter(description = "информация о новом герое", required = true) @RequestBody HeroRequestDto data) {
        Hero createData = mapper.heroRequestDtoToHero(data);
        return mapper.heroToHeroResponseDto(service.create(createData));
    }

    @GetMapping(value = "/{id}", produces = MediaType.APPLICATION_JSON_VALUE)
    @Operation(summary = "Получение информации о герое")
    public HeroResponseDto findById(@Parameter(description = "идентификатор героя", example = "5faff021-0f03-4667-9aea-e6d643705437", required = true) @PathVariable String id) {
        return mapper.heroToHeroResponseDto(service.getById(id));
    }

    @GetMapping(produces = MediaType.APPLICATION_JSON_VALUE)
    @Operation(summary = "Получение информации о героях")
    public List<HeroResponseDto> findAll() {
        return service.findAll().stream().map(mapper::heroToHeroResponseDto).collect(toList());
    }
}
