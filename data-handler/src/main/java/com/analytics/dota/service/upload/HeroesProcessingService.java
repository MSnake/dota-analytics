package com.analytics.dota.service.upload;

import com.analytics.dota.config.opendota.OpenDotaConfiguration;
import com.analytics.dota.db.model.FileMetadata;
import com.analytics.dota.db.model.Hero;
import com.analytics.dota.mapper.HeroModelMapper;
import com.analytics.dota.model.ProcessingDataType;
import com.analytics.dota.model.opendota.HeroInfo;
import com.analytics.dota.service.ConstantService;
import com.analytics.dota.service.HeroService;
import com.analytics.dota.service.OpenDotaDataProcessing;
import com.analytics.dota.service.file.FileService;
import com.analytics.dota.service.opendota.OpenDotaClientService;
import com.analytics.dota.service.opendota.OpenDotaMapperHelper;
import com.analytics.dota.utils.NotFoundException;
import lombok.extern.slf4j.Slf4j;
import org.springframework.core.io.Resource;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

import java.io.IOException;
import java.util.Map;

@Service
@Slf4j
public class HeroesProcessingService extends OpenDotaDataProcessing {

    private final OpenDotaConfiguration openDotaConfiguration;
    private final HeroService heroService;
    private final FileService fileService;
    private final ConstantService constantService;
    private final HeroModelMapper heroModelMapper;

    public HeroesProcessingService(OpenDotaClientService openDotaClientService, OpenDotaMapperHelper openDotaMapperHelper,
                                   OpenDotaConfiguration openDotaConfiguration, HeroService heroService, FileService fileService,
                                   ConstantService constantService, HeroModelMapper heroModelMapper) {
        super(openDotaClientService, openDotaMapperHelper);
        this.openDotaConfiguration = openDotaConfiguration;
        this.heroService = heroService;
        this.fileService = fileService;
        this.constantService = constantService;
        this.heroModelMapper = heroModelMapper;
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
                Hero hero = heroModelMapper.heroInfoToHero(heroInfo);
                hero.setId(founded.getId());
                hero.setImageUrl(founded.getImageUrl());
                updateImageUrl(hero);
                setImageId(hero);
                if (!StringUtils.hasText(hero.getName())) {
                    hero.setName(key);
                    setImageId(hero);
                    log.warn("Empty hero name: {}", heroInfo);
                }
                heroService.update(hero);
            } else {
                Hero hero = heroModelMapper.heroInfoToHero(heroInfo);
                updateImageUrl(hero);
                setImageId(hero);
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
            hero.setImageUrl(openDotaConfiguration.url() + hero.getImageUrl());
        } else {
            log.warn("empty hero image url in hero: {}", hero.getName());
        }
        if (StringUtils.hasText(hero.getIconUrl())) {
            hero.setIconUrl(openDotaConfiguration.url() + hero.getIconUrl());
        } else {
            log.warn("empty hero icon url in hero: {}", hero.getName());
        }
    }

    private void setImageId(Hero hero) {
        if (StringUtils.hasText(hero.getName())) {
            if (StringUtils.hasText(hero.getImageId())) {
                fileService.remove(hero.getImageId());
            }
            try {
                Resource heroImageFile = constantService.getHeroImageFile(hero.getName());
                FileMetadata uploaded = fileService.upload(heroImageFile.getFilename(), heroImageFile.contentLength(),
                        ConstantService.CONSTANT_HERO_IMAGES_ICON_CONTENT_TYPE, heroImageFile.getInputStream());
                hero.setImageId(uploaded.getId());
            } catch (NotFoundException | IOException e) {
                log.warn(e.getMessage());
            }
        }
    }
}
