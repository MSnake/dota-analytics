package com.analytics.dota.service;

import com.analytics.dota.db.model.Hero;
import com.analytics.dota.db.model.Item;
import com.analytics.dota.db.model.ProTeam;
import com.analytics.dota.db.model.ProTeamOfficialMatch;
import com.analytics.dota.mapper.ModelMapper;
import com.analytics.dota.model.opendota.HeroInfo;
import com.analytics.dota.model.opendota.ItemInfo;
import com.analytics.dota.model.opendota.ProMatchInfo;
import com.analytics.dota.model.opendota.TeamInfo;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Slf4j
public class OpenDotaProcessingService {

    private final static Double MIN_TEAM_RATING = Double.valueOf(1150);

    private final OpenDotaClient openDotaClient;
    private final ItemService itemService;
    private final HeroService heroService;
    private final ProTeamService proTeamService;
    private final ModelMapper mapper;

    public void uploadItems() {
        Map<String, ItemInfo> allItems = openDotaClient.getAllItems();
        allItems.keySet().forEach(key -> {
            ItemInfo itemInfo = allItems.get(key);
            if (itemService.existsItemByItemId(itemInfo.getId())) {
                Item founded = itemService.findByItemId(itemInfo.getId());
                Item item = mapper.itemInfoToItem(itemInfo);
                item.setId(founded.getId());
                if (!StringUtils.hasText(item.getName())) {
                    item.setName(key);
                    log.warn("empty item name: {}", itemInfo);
                }
                itemService.update(item);
            } else {
                Item item = mapper.itemInfoToItem(itemInfo);
                if (!StringUtils.hasText(item.getName())) {
                    item.setName(key);
                    log.warn("empty item name: {}", itemInfo);
                }
                itemService.create(item);
            }
        });
    }

    public void uploadHeroes() {
        Map<String, HeroInfo> allHeroes = openDotaClient.getAllHeroes();
        allHeroes.keySet().forEach(key -> {
            HeroInfo heroInfo = allHeroes.get(key);
            if (heroService.existsHeroByHeroId(heroInfo.getId())) {
                Hero founded = heroService.findByHeroId(heroInfo.getId());
                Hero hero = mapper.heroInfoToHero(heroInfo);
                hero.setId(founded.getId());
                if (!StringUtils.hasText(hero.getName())) {
                    hero.setName(key);
                    log.warn("empty hero name: {}", heroInfo);
                }
                heroService.update(hero);
            } else {
                Hero hero = mapper.heroInfoToHero(heroInfo);
                if (!StringUtils.hasText(hero.getName())) {
                    hero.setName(key);
                    log.warn("empty item name: {}", heroInfo);
                }
                heroService.create(hero);
            }
        });
    }

    public void uploadTeams() {
        Integer currentPage = 0;
        Double minRating = Double.MAX_VALUE;
        while (minRating > MIN_TEAM_RATING) {
            List<TeamInfo> teamsByPage = openDotaClient.getTeamsByPage(currentPage++);
            minRating = teamsByPage.stream().map(TeamInfo::getRating).min(Double::compareTo).orElse(0d);
            teamsByPage.stream().filter(data -> data.getRating() >= MIN_TEAM_RATING).forEach(data -> {
                ProTeam proTeam = mapper.teamInfoToProTeam(data);
                proTeamService.create(proTeam);
            });
        }
    }

    public void uploadProMatches() {
        List<ProMatchInfo> proMatches = openDotaClient.getProMatches();
        List<ProTeamOfficialMatch> proTeamOfficialMatches = proMatches.stream()
                .map(data -> {
                    ProTeamOfficialMatch proTeamOfficialMatch = mapper.proMatchInfoToProTeamOfficialMatch(data);

                    return proTeamOfficialMatch;
                }).collect(Collectors.toList());
        log.info("");
    }
}
