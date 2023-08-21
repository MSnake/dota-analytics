package com.analytics.dota.controller;

import com.analytics.dota.mapper.ModelMapper;
import com.analytics.dota.model.response.ProPlayerStatisticResponseDto;
import com.analytics.dota.model.response.ProTeamStatisticResponseDto;
import com.analytics.dota.service.ProPlayerStatisticService;
import com.analytics.dota.service.ProTeamStatisticService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * Контроллер для работы со статистикой
 */
@RestController
@RequiredArgsConstructor
@RequestMapping("/statistic")
@Tag(name = "Statistic", description = "API для работы со статистикой")
public class StatisticController {

    private final ProTeamStatisticService proTeamStatisticService;
    private final ProPlayerStatisticService proPlayerStatisticService;
    private final ModelMapper mapper;

    @GetMapping(value = "/pro/team/{id}/main", produces = MediaType.APPLICATION_JSON_VALUE)
    @Operation(summary = "Получение основной статистики заданной про команды")
    public ProTeamStatisticResponseDto findMainProTeamStatistic(@Parameter(description = "идентификатор про команды", example = "5faff021-0f03-4667-9aea-e6d643705437", required = true) @PathVariable String id) {
        return mapper.proTeamStatisticToProTeamStatisticResponseDto(proTeamStatisticService.getById(id));
    }

    @GetMapping(value = "/pro/player/{id}/main", produces = MediaType.APPLICATION_JSON_VALUE)
    @Operation(summary = "Получение основной статистики заданного про игрока")
    public ProPlayerStatisticResponseDto findMainProPlayerStatistic(@Parameter(description = "идентификатор про игрока", example = "5faff021-0f03-4667-9aea-e6d643705437", required = true) @PathVariable String id) {
        return mapper.proPlayerStatisticToProPlayerStatisticResponseDto(proPlayerStatisticService.getById(id));
    }
}
