package com.analytics.dota.service.processing.upload;

import com.analytics.dota.db.model.Hero;
import com.analytics.dota.mapper.ModelMapper;
import com.analytics.dota.model.ProcessingDataType;
import com.analytics.dota.model.opendota.HeroInfo;
import com.analytics.dota.service.HeroService;
import com.analytics.dota.service.opendota.OpenDotaClientService;
import com.analytics.dota.service.opendota.OpenDotaMapperHelper;
import com.analytics.dota.service.processing.OpenDotaDataProcessing;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

import java.util.Map;

@Service
@Slf4j
public class HeroesProcessingService extends OpenDotaDataProcessing {

    private final HeroService heroService;

    public HeroesProcessingService(OpenDotaClientService openDotaClientService, OpenDotaMapperHelper openDotaMapperHelper,
                                   ModelMapper mapper, HeroService heroService) {
        super(openDotaClientService, openDotaMapperHelper, mapper);
        this.heroService = heroService;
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
                Hero founded = heroService.findByHeroId(heroInfo.getId()).get();
                Hero hero = mapper.heroInfoToHero(heroInfo);
                hero.setId(founded.getId());
                if (!StringUtils.hasText(hero.getName())) {
                    hero.setName(key);
                    log.warn("Empty hero name: {}", heroInfo);
                }
                heroService.update(hero);
            } else {
                Hero hero = mapper.heroInfoToHero(heroInfo);
                if (!StringUtils.hasText(hero.getName())) {
                    hero.setName(key);
                    log.warn("Empty item name: {}", heroInfo);
                }
                heroService.create(hero);
            }
        });
    }
}
