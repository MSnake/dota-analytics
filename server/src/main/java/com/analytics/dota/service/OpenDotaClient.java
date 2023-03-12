package com.analytics.dota.service;

import com.analytics.dota.model.opendota.HeroInfo;
import com.analytics.dota.model.opendota.ItemInfo;
import org.springframework.web.service.annotation.GetExchange;
import org.springframework.web.service.annotation.HttpExchange;

import java.util.Map;

@HttpExchange(url = "/api", accept = "application/json", contentType = "application/json")
public interface OpenDotaClient {

    @GetExchange("/constants/items")
    Map<String, ItemInfo> getAllItems();

    @GetExchange("/constants/heroes")
    Map<String, HeroInfo> getAllHeroes();

}
