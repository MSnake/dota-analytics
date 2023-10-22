package com.analytics.dota.service.opendota;

import com.analytics.dota.model.opendota.HeroInfo;
import com.analytics.dota.model.opendota.ItemInfo;
import com.analytics.dota.model.opendota.ProMatchInfo;
import com.analytics.dota.model.opendota.ProTeamRosterPlayerInfo;
import com.analytics.dota.model.opendota.TeamInfo;
import com.analytics.dota.model.opendota.matches.MatchInfo;
import com.analytics.dota.model.opendota.playerInfo.PlayerInfo;
import org.springframework.retry.annotation.Backoff;
import org.springframework.retry.annotation.Retryable;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.reactive.function.client.WebClientResponseException;
import org.springframework.web.service.annotation.GetExchange;
import org.springframework.web.service.annotation.HttpExchange;

import java.util.List;
import java.util.Map;

@HttpExchange(url = "/api", accept = "application/json", contentType = "application/json")
public interface OpenDotaClient {

    @GetExchange("/constants/items")
    @Retryable(maxAttempts = 5, value = {WebClientResponseException.class, IllegalStateException.class, WebClientResponseException.TooManyRequests.class},
            backoff = @Backoff(delay = 300000, multiplier = 2))
    Map<String, ItemInfo> getAllItems();

    @GetExchange("/constants/heroes")
    @Retryable(maxAttempts = 5, value = {WebClientResponseException.class, IllegalStateException.class, WebClientResponseException.TooManyRequests.class},
            backoff = @Backoff(delay = 300000, multiplier = 2))
    Map<String, HeroInfo> getAllHeroes();

    @GetExchange("/proMatches")
    @Retryable(maxAttempts = 5, value = {WebClientResponseException.class, IllegalStateException.class, WebClientResponseException.TooManyRequests.class},
            backoff = @Backoff(delay = 300000, multiplier = 2))
    List<ProMatchInfo> getProMatches();

    @GetExchange("/proMatches")
    @Retryable(maxAttempts = 5, value = {WebClientResponseException.class, IllegalStateException.class, WebClientResponseException.TooManyRequests.class},
            backoff = @Backoff(delay = 300000, multiplier = 2))
    List<ProMatchInfo> getProMatchesLessThanMatchId(@RequestParam("less_than_match_id") Long matchId);

    @GetExchange("/teams")
    @Retryable(maxAttempts = 5, value = {WebClientResponseException.class, IllegalStateException.class, WebClientResponseException.TooManyRequests.class},
            backoff = @Backoff(delay = 300000, multiplier = 2))
    List<TeamInfo> getTeamsByPage(@RequestParam("page") Integer page);

    @GetExchange("/teams/{id}")
    @Retryable(maxAttempts = 5, value = {WebClientResponseException.class, IllegalStateException.class, WebClientResponseException.TooManyRequests.class},
            backoff = @Backoff(delay = 300000, multiplier = 2))
    TeamInfo getTeamById(@PathVariable("id") Integer id);

    @GetExchange("/teams/{id}/players")
    @Retryable(maxAttempts = 5, value = {WebClientResponseException.class, IllegalStateException.class, WebClientResponseException.TooManyRequests.class},
            backoff = @Backoff(delay = 300000, multiplier = 2))
    List<ProTeamRosterPlayerInfo> getTeamPlayersByTeamId(@PathVariable("id") Integer id);

    @GetExchange("/players/{accountId}")
    @Retryable(maxAttempts = 5, value = {WebClientResponseException.class, IllegalStateException.class, WebClientResponseException.TooManyRequests.class},
            backoff = @Backoff(delay = 300000, multiplier = 2))
    PlayerInfo getPlayerInfo(@PathVariable("accountId") Long accountId);

    @GetExchange("/matches/{id}")
    @Retryable(maxAttempts = 5, value = {WebClientResponseException.class, IllegalStateException.class, WebClientResponseException.TooManyRequests.class},
            backoff = @Backoff(delay = 300000, multiplier = 2))
    MatchInfo getMatchById(@PathVariable("id") Long id);

}
