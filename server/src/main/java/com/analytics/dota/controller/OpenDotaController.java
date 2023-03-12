package com.analytics.dota.controller;

import com.analytics.dota.db.model.ProTeamOfficialMatch;
import com.analytics.dota.mapper.ModelMapper;
import com.analytics.dota.model.opendota.HeroInfo;
import com.analytics.dota.model.opendota.ItemInfo;
import com.analytics.dota.model.opendota.ProMatchInfo;
import com.analytics.dota.model.response.ProTeamOfficialMatchResponseDto;
import com.analytics.dota.service.OpenDotaClient;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalTime;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

/**
 * Контроллер для работы с opendota
 */
@RestController
@RequiredArgsConstructor
@RequestMapping("/opendota")
@Tag(name = "OpenDota", description = "API для работы с opendota")
@Slf4j
public class OpenDotaController {

    private final OpenDotaClient openDotaClient;
    private final ModelMapper mapper;

    @GetMapping(value = "/pro/matches")
    @Operation(summary = "Получение информации о про матчах")
    public List<ProTeamOfficialMatchResponseDto> getProMatches(@Parameter(description = "идентификатор матча", example = "123456789", required = false)
                                            @RequestParam(name = "lessThanMatchId", required = false) Long lessThanMatchId) {
        List<ProMatchInfo> proMatches = (lessThanMatchId == null) ? openDotaClient.getProMatches() : openDotaClient.getProMatchesLessThanMatchId(lessThanMatchId);
        return proMatches.stream()
                .map(data-> mapper.proMatchInfoToProTeamOfficialMatch(data))
                .map(data-> mapper.proTeamOfficialMatchToProTeamOfficialMatchResponseDto(data))
                .collect(Collectors.toList());
    }

    @GetMapping(value = "/heroes")
    @Operation(summary = "Получение информации о героях")
    public Map<String, HeroInfo> getAllHeroes() {
        return openDotaClient.getAllHeroes();
    }

    @GetMapping(value = "/items")
    @Operation(summary = "Получение информации о предметах")
    public Map<String, ItemInfo> getAllItems() {
        return openDotaClient.getAllItems();
    }
}
