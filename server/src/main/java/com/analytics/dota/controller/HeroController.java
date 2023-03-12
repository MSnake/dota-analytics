package com.analytics.dota.controller;

import com.analytics.dota.db.model.Hero;
import com.analytics.dota.db.model.Item;
import com.analytics.dota.mapper.ModelMapper;
import com.analytics.dota.model.request.HeroRequestDto;
import com.analytics.dota.model.request.ItemRequestDto;
import com.analytics.dota.model.response.HeroResponseDto;
import com.analytics.dota.model.response.ItemResponseDto;
import com.analytics.dota.service.HeroService;
import com.analytics.dota.service.ItemService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

/**
 * Контроллер для работы с сущностью "Hero"
 */
@RestController
@RequiredArgsConstructor
@RequestMapping("/hero")
@Tag(name = "Hero", description = "API для работы со справочником героев")
public class HeroController {
    private final HeroService service;
    private final ModelMapper mapper;

    @PostMapping(value = "/create", consumes = MediaType.APPLICATION_JSON_VALUE, produces = MediaType.APPLICATION_JSON_VALUE)
    @Operation(summary = "Создание информации о новом герое")
    public HeroResponseDto create(@Parameter(description = "информация о новом герое", required = true) @RequestBody HeroRequestDto data) {
        Hero createData = mapper.heroRequestDtoToHero(data);
        return mapper.heroToHeroResponseDto(service.create(createData));
    }

    @GetMapping(value = "/{id}", produces = MediaType.APPLICATION_JSON_VALUE)
    @Operation(summary = "Получение информации о герое")
    public HeroResponseDto findById(@Parameter(description = "идентификатор героя", example = "5faff021-0f03-4667-9aea-e6d643705437", required = true) @PathVariable String id) {
        return mapper.heroToHeroResponseDto(service.findById(id));
    }


    @GetMapping(produces = MediaType.APPLICATION_JSON_VALUE)
    @Operation(summary = "Получение информации о героях")
    public List<HeroResponseDto> findAll() {
        return service.findAll().stream().map(data -> mapper.heroToHeroResponseDto(data)).collect(Collectors.toList());
    }

    @DeleteMapping(value = "/{id}", produces = MediaType.APPLICATION_JSON_VALUE)
    @Operation(summary = "Удаление информации о герое")
    public void removeById(@Parameter(description = "идентификатор героя", example = "5faff021-0f03-4667-9aea-e6d643705437", required = true) @PathVariable String id) {
        service.remove(id);
    }
}
