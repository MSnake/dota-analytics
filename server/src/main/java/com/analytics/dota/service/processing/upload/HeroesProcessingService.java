package com.analytics.dota.service.processing.upload;

import com.analytics.dota.config.OpenDotaConfiguration;
import com.analytics.dota.db.model.Hero;
import com.analytics.dota.mapper.ModelMapper;
import com.analytics.dota.model.ProcessingDataType;
import com.analytics.dota.model.opendota.HeroInfo;
import com.analytics.dota.service.HeroService;
import com.analytics.dota.service.opendota.OpenDotaClientService;
import com.analytics.dota.service.opendota.OpenDotaMapperHelper;
import com.analytics.dota.service.processing.OpenDotaDataProcessing;
import com.analytics.dota.utils.NotFoundException;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

import java.util.Map;

@Service
@Slf4j
public class HeroesProcessingService extends OpenDotaDataProcessing {

    private final HeroService heroService;
    private final OpenDotaConfiguration openDotaConfiguration;

    public HeroesProcessingService(OpenDotaClientService openDotaClientService, OpenDotaMapperHelper openDotaMapperHelper,
                                   ModelMapper mapper, HeroService heroService, OpenDotaConfiguration openDotaConfiguration) {
        super(openDotaClientService, openDotaMapperHelper, mapper);
        this.heroService = heroService;
        this.openDotaConfiguration = openDotaConfiguration;
    }

    @Override
    public ProcessingDataType getType() {
        return ProcessingDataType.HERO;
    }

    @Override
    public void execute() {
        Map<String, HeroInfo> allHeroes = openDotaClientService.getAllHeroesInfo();
        allHeroes.keySet().forEach(key -> {
            HeroInfo heroInfo = allHeroes.get(key);
            if (heroService.existsHeroByHeroId(heroInfo.getId())) {
                Hero founded = heroService.findByHeroId(heroInfo.getId())
                        .orElseThrow(() -> new NotFoundException("HeroesProcessingService::execute not found hero by hero id = " + heroInfo.getId()));
                Hero hero = mapper.heroInfoToHero(heroInfo);
                hero.setId(founded.getId());
                updateImageUrl(hero);
                if (!StringUtils.hasText(hero.getName())) {
                    hero.setName(key);
                    log.warn("Empty hero name: {}", heroInfo);
                }
                heroService.update(hero);
            } else {
                Hero hero = mapper.heroInfoToHero(heroInfo);
                updateImageUrl(hero);
                if (!StringUtils.hasText(hero.getName())) {
                    hero.setName(key);
                    log.warn("Empty item name: {}", heroInfo);
                }
                heroService.create(hero);
            }
        });
    }

    private void updateImageUrl(Hero hero) {
        if (StringUtils.hasText(hero.getImageUrl())) {
            hero.setImageUrl(openDotaConfiguration.getUrl() + hero.getImageUrl());
        } else {
            log.warn("empty hero image url in hero: {}", hero.getName());
        }
        if (StringUtils.hasText(hero.getIconUrl())) {
            hero.setImageUrl(openDotaConfiguration.getUrl() + hero.getIconUrl());
        } else {
            log.warn("empty hero icon url in hero: {}", hero.getName());
        }
    }
}
