package com.analytics.dota.controller;

import com.analytics.dota.db.model.Event;
import com.analytics.dota.mapper.EventModelMapper;
import com.analytics.dota.model.request.EventRequestDto;
import com.analytics.dota.model.response.EventResponseDto;
import com.analytics.dota.service.EventService;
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
 * Контроллер для работы с сущностью "Event"
 */
@RestController
@RequiredArgsConstructor
@RequestMapping("/event")
@Tag(name = "Event", description = "API для работы со справочником событий/турниров")
public class EventController {
    private final EventService service;
    private final EventModelMapper mapper;

    @PostMapping(value = "/create", consumes = MediaType.APPLICATION_JSON_VALUE, produces = MediaType.APPLICATION_JSON_VALUE)
    @Operation(summary = "Создание информации о новом событии/турнире")
    public EventResponseDto create(@Parameter(description = "информация о новом событии/турнире", required = true) @RequestBody EventRequestDto data) {
        Event createData = mapper.eventRequestDtoToEvent(data);
        return mapper.eventToEventResponseDto(service.create(createData));
    }

    @GetMapping(value = "/{id}", produces = MediaType.APPLICATION_JSON_VALUE)
    @Operation(summary = "Получение информации о событии(турнире)")
    public EventResponseDto findById(@Parameter(description = "идентификатор события/турнира", example = "5faff021-0f03-4667-9aea-e6d643705437", required = true) @PathVariable String id) {
        return mapper.eventToEventResponseDto(service.getById(id));
    }

    @GetMapping(produces = MediaType.APPLICATION_JSON_VALUE)
    @Operation(summary = "Получение информации о событиях/турнирах")
    public List<EventResponseDto> findAll() {
        return service.findAll().stream().map(mapper::eventToEventResponseDto).collect(toList());
    }
}
