package com.analytics.dota.controller;

import com.analytics.dota.mapper.StatisticModelMapper;
import com.analytics.dota.model.response.ProPlayerHeroStatInfoResponseDto;
import com.analytics.dota.model.response.ProPlayerStatisticResponseDto;
import com.analytics.dota.model.response.ProTeamPicksBansStatisticResponseDto;
import com.analytics.dota.model.response.ProTeamPlayerHeroesStatisticResponseDto;
import com.analytics.dota.model.response.ProTeamStatisticResponseDto;
import com.analytics.dota.model.response.versus.TeamsVersusSeriesResultResponseDto;
import com.analytics.dota.service.ProPlayerStatisticService;
import com.analytics.dota.service.ProTeamStatisticService;
import com.analytics.dota.service.StatisticService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.Comparator;
import java.util.List;

import static java.util.stream.Collectors.toList;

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
    private final StatisticService statisticService;
    private final StatisticModelMapper mapper;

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

    @GetMapping(value = "/pro/team/{id}/players", produces = MediaType.APPLICATION_JSON_VALUE)
    @Operation(summary = "Получение статистики по игрокам заданной про команды")
    public List<ProPlayerStatisticResponseDto> findProTeamPlayersStatistic(@Parameter(description = "идентификатор про команды", example = "5faff021-0f03-4667-9aea-e6d643705437", required = true) @PathVariable String id) {
        return statisticService.findProTeamPlayersStatistic(id).stream().map(mapper::proPlayerStatisticToProPlayerStatisticResponseDto).toList();
    }

    @GetMapping(value = "/pro/team/{id}/players/hero/stat", produces = MediaType.APPLICATION_JSON_VALUE)
    @Operation(summary = "Получение статистики по героям игроков заданной про команды")
    public List<ProTeamPlayerHeroesStatisticResponseDto> findProTeamPlayersHeroesStatistic(@Parameter(description = "идентификатор про команды", example = "5faff021-0f03-4667-9aea-e6d643705437", required = true) @PathVariable String id,
                                                                                           @Parameter(description = "количество героев(по умолчанию 3)", example = "5", required = false) @RequestParam(defaultValue = "3", required = true) Integer topCount) {
        return statisticService.findProTeamPlayersHeroesStatistic(id, topCount).stream()
                .map(mapper::proTeamPlayerHeroesStatisticResponseDtoToProPlayerStatisticResponseDto).toList();
    }

    @GetMapping(value = "/pro/player/{id}/hero/stat", produces = MediaType.APPLICATION_JSON_VALUE)
    @Operation(summary = "Получение статистики по героям заданного про игрока")
    public List<ProPlayerHeroStatInfoResponseDto> findPlayerHeroesStatistic(@Parameter(description = "идентификатор про игрока", example = "5faff021-0f03-4667-9aea-e6d643705437", required = true) @PathVariable String id,
                                                                            @Parameter(description = "количество героев(по умолчанию 3)", example = "5", required = false) @RequestParam(defaultValue = "3", required = true) Integer topCount) {
        return proPlayerStatisticService.findPlayerHeroesStatistic(id, topCount).stream().map(mapper::proPlayerHeroStatInfoToProPlayerHeroStatInfoResponseDto).toList();
    }

    @GetMapping(value = "/pro/team/{id}/picks-bans", produces = MediaType.APPLICATION_JSON_VALUE)
    @Operation(summary = "Получение статистики по пикам/банам героев заданной про команды")
    public ProTeamPicksBansStatisticResponseDto findProTeamPicksBansStatistic(@Parameter(description = "идентификатор про команды", example = "5faff021-0f03-4667-9aea-e6d643705437", required = true) @PathVariable String id,
                                                                              @Parameter(description = "количество пиков и банов(по умолчанию 10)", example = "5", required = false) @RequestParam(defaultValue = "10", required = true) Integer topCount) {
        return mapper.proTeamPicksBansStatisticToProTeamPicksBansStatisticResponseDto(statisticService.findProTeamPickBansStatistic(id, topCount));
    }

    @GetMapping(value = "/pro/team/{firstId}/vs/{secondId}", produces = MediaType.APPLICATION_JSON_VALUE)
    @Operation(summary = "Получение информации об истории противостояния двух команд")
    public List<TeamsVersusSeriesResultResponseDto> findVersusHistory(@Parameter(description = "идентификатор первой про команды", example = "5faff021-0f03-4667-9aea-e6d643705437", required = true) @PathVariable String firstId,
                                                                      @Parameter(description = "идентификатор второй про команды", example = "5faff021-0f03-4667-9aea-e6d643705437", required = true) @PathVariable String secondId) {
        return proTeamStatisticService.findVersusHistory(firstId, secondId).stream()
                .map(mapper::teamsVersusSeriesResultToTeamsVersusSeriesResultResponseDto)
                .sorted(Comparator.comparing(TeamsVersusSeriesResultResponseDto::getMatchDate))
                .collect(toList());
    }
}
