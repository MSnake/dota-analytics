package com.analytics.dota.service;

import com.analytics.dota.db.model.Hero;
import com.analytics.dota.db.model.Item;
import com.analytics.dota.mapper.ModelMapper;
import com.analytics.dota.model.opendota.HeroInfo;
import com.analytics.dota.model.opendota.ItemInfo;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

import java.util.Map;

@Service
@RequiredArgsConstructor
@Slf4j
public class OpenDotaProcessingService {
    private final OpenDotaClient openDotaClient;
    private final ItemService itemService;
    private final HeroService heroService;
    private final ModelMapper modelMapper;

    public void uploadItems() {
        Map<String, ItemInfo> allItems = openDotaClient.getAllItems();
        allItems.keySet().forEach(key -> {
            ItemInfo itemInfo = allItems.get(key);
            if (itemService.existsItemByItemId(itemInfo.getId())) {
                Item founded = itemService.findByItemId(itemInfo.getId());
                Item item = modelMapper.itemInfoToItem(itemInfo);
                item.setId(founded.getId());
                if (!StringUtils.hasText(item.getName())) {
                    item.setName(key);
                    log.warn("empty item name: {}", itemInfo);
                }
                itemService.update(item);
            } else {
                Item item = modelMapper.itemInfoToItem(itemInfo);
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
                Hero hero = modelMapper.heroInfoToHero(heroInfo);
                hero.setId(founded.getId());
                if (!StringUtils.hasText(hero.getName())) {
                    hero.setName(key);
                    log.warn("empty hero name: {}", heroInfo);
                }
                heroService.update(hero);
            } else {
                Hero hero = modelMapper.heroInfoToHero(heroInfo);
                if (!StringUtils.hasText(hero.getName())) {
                    hero.setName(key);
                    log.warn("empty item name: {}", heroInfo);
                }
                heroService.create(hero);
            }
        });
    }
}
