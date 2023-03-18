package com.analytics.dota.service;

import com.analytics.dota.model.opendota.HeroInfo;
import com.analytics.dota.model.opendota.ItemInfo;
import com.analytics.dota.model.opendota.ProMatchInfo;
import com.analytics.dota.model.opendota.TeamInfo;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.service.annotation.GetExchange;
import org.springframework.web.service.annotation.HttpExchange;

import java.util.List;
import java.util.Map;

@HttpExchange(url = "/api", accept = "application/json", contentType = "application/json")
public interface OpenDotaClient {

    @GetExchange("/constants/items")
    Map<String, ItemInfo> getAllItems();

    @GetExchange("/constants/heroes")
    Map<String, HeroInfo> getAllHeroes();

    @GetExchange("/proMatches")
    List<ProMatchInfo> getProMatches();

    @GetExchange("/proMatches")
    List<ProMatchInfo> getProMatchesLessThanMatchId(@RequestParam("less_than_match_id") Long matchId);

    @GetExchange("/teams")
    List<TeamInfo> getTeamsByPage(@RequestParam("page") Integer page);

}
