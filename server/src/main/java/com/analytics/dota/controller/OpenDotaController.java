package com.analytics.dota.controller;

import com.analytics.dota.model.opendota.HeroInfo;
import com.analytics.dota.model.opendota.ItemInfo;
import com.analytics.dota.model.opendota.ProMatchInfo;
import com.analytics.dota.service.OpenDotaClient;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.Map;

/**
 * Контроллер для работы с opendota
 */
@RestController
@RequiredArgsConstructor
@RequestMapping("/opendota")
@Tag(name = "OpenDota", description = "API для работы с opendota")
public class OpenDotaController {

    private final OpenDotaClient openDotaClient;

    @GetMapping(value = "/pro/matches")
    @Operation(summary = "Получение информации о про матчах")
    public List<ProMatchInfo> getProMatches(@Parameter(description = "идентификатор матча", example = "123456789", required = false)
                                            @RequestParam(name = "lessThanMatchId", required = false) Long lessThanMatchId) {
        return (lessThanMatchId == null) ? openDotaClient.getProMatches() : openDotaClient.getProMatchesLessThanMatchId(lessThanMatchId);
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
