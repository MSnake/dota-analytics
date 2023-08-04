package com.analytics.dota.controller;

import com.analytics.dota.db.model.MatchCalendar;
import com.analytics.dota.mapper.ModelMapper;
import com.analytics.dota.model.request.MatchCalendarRequestDto;
import com.analytics.dota.model.response.MatchCalendarResponseDto;
import com.analytics.dota.service.MatchCalendarService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;

/**
 * Контроллер для работы с сущностью "MatchCalendar"
 */
@RestController
@RequiredArgsConstructor
@RequestMapping("/match/calendar")
@Tag(name = "MatchCalendar", description = "API для работы с календарем встреч/матчей")
public class MatchCalendarController {
    private final MatchCalendarService service;
    private final ModelMapper mapper;

    @PostMapping(value = "/create", consumes = MediaType.APPLICATION_JSON_VALUE, produces = MediaType.APPLICATION_JSON_VALUE)
    @Operation(summary = "Создание информации о новой встрече/матче")
    public MatchCalendarResponseDto create(@Parameter(description = "информация о новой встрече/матче", required = true) @RequestBody MatchCalendarRequestDto data) {
        MatchCalendar createData = mapper.matchCalendarRequestDtoToMatchCalendar(data);
        return mapper.matchCalendarToMatchCalendarResponseDto(service.create(createData));
    }

    @PostMapping(value = "/{id}/update", consumes = MediaType.APPLICATION_JSON_VALUE, produces = MediaType.APPLICATION_JSON_VALUE)
    @Operation(summary = "Обновление информации о встрече/матче")
    public MatchCalendarResponseDto create(@Parameter(description = "идентификатор встречи/матча", example = "5faff021-0f03-4667-9aea-e6d643705437", required = true) @PathVariable String id,
                                           @Parameter(description = "обновленная информация о встрече/матче", required = true) @RequestBody MatchCalendarRequestDto data) {
        MatchCalendar toUpdate = mapper.matchCalendarRequestDtoToMatchCalendar(data);
        toUpdate.setId(id);
        return mapper.matchCalendarToMatchCalendarResponseDto(service.update(toUpdate));
    }

    @GetMapping(value = "/{id}", produces = MediaType.APPLICATION_JSON_VALUE)
    @Operation(summary = "Получение информации о встрече/матче")
    public MatchCalendarResponseDto findById(@Parameter(description = "идентификатор встречи/матча", example = "5faff021-0f03-4667-9aea-e6d643705437", required = true) @PathVariable String id) {
        return mapper.matchCalendarToMatchCalendarResponseDto(service.getById(id));
    }

    @GetMapping(produces = MediaType.APPLICATION_JSON_VALUE)
    @Operation(summary = "Получение информации обо всех встречах/матчах")
    public List<MatchCalendarResponseDto> findAll(@Parameter(description = "дата начала поиска матчей", example = "2023-04-10T00:00")
                                                  @RequestParam(value = "startDateTime", required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime startDateTime) {

        if (Objects.nonNull(startDateTime)) {
            return service.findMatchesAfterDate(startDateTime).stream().map(mapper::matchCalendarToMatchCalendarResponseDto).collect(Collectors.toList());
        }
        return service.findAll().stream().map(mapper::matchCalendarToMatchCalendarResponseDto).collect(Collectors.toList());
    }

    @GetMapping(value = "/event/{id}", produces = MediaType.APPLICATION_JSON_VALUE)
    @Operation(summary = "Получение информации обо всех встречах/матчах заданного события/турнира")
    public List<MatchCalendarResponseDto> findMatchesForEvent(@Parameter(description = "идентификатор события/турнира", example = "5faff021-0f03-4667-9aea-e6d643705437", required = true) @PathVariable String id,
                                                              @Parameter(description = "дата начала поиска матчей", example = "2023-04-10T00:00")
                                                              @RequestParam(value = "startDateTime", required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime startDateTime) {
        if (Objects.nonNull(startDateTime)) {
            return service.findMatchesForEventAndEventDateAfter(id, startDateTime).stream().map(mapper::matchCalendarToMatchCalendarResponseDto).collect(Collectors.toList());
        }
        return service.findMatchesForEvent(id).stream().map(mapper::matchCalendarToMatchCalendarResponseDto).collect(Collectors.toList());
    }

    @GetMapping(value = "/team/{id}", produces = MediaType.APPLICATION_JSON_VALUE)
    @Operation(summary = "Получение информации обо всех встречах/матчах заданной команды")
    public List<MatchCalendarResponseDto> findMatchesForTeam(@Parameter(description = "идентификатор команды", example = "5faff021-0f03-4667-9aea-e6d643705437", required = true) @PathVariable String id,
                                                             @Parameter(description = "дата начала поиска матчей", example = "2023-04-10T00:00")
                                                             @RequestParam(value = "startDateTime", required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime startDateTime) {
        if (Objects.nonNull(startDateTime)) {
            return service.findMatchesForTeamAndEventDateAfter(id, startDateTime).stream().map(mapper::matchCalendarToMatchCalendarResponseDto).collect(Collectors.toList());
        }
        return service.findMatchesForTeam(id).stream().map(mapper::matchCalendarToMatchCalendarResponseDto).collect(Collectors.toList());
    }

    @DeleteMapping(value = "/{id}", produces = MediaType.APPLICATION_JSON_VALUE)
    @Operation(summary = "Удаление информации о встрече/матче")
    public void removeById(@Parameter(description = "идентификатор встречи", example = "5faff021-0f03-4667-9aea-e6d643705437", required = true) @PathVariable String id) {
        service.remove(id);
    }
}
