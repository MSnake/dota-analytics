package com.analytics.dota.service;

import com.analytics.dota.utils.NotFoundException;
import jakarta.validation.constraints.NotBlank;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.core.io.ClassPathResource;
import org.springframework.core.io.Resource;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
@Slf4j
public class ConstantService {
    public final static String CONSTANT_BASE_FOLDER = "constants";
    public final static String CONSTANT_IMAGES_FOLDER = "constants/images";
    public final static String CONSTANT_HERO_IMAGES_FOLDER = "constants/images/heroes";
    public final static String CONSTANT_HERO_IMAGES_ICON_POSTFIX = "_icon";
    public final static String CONSTANT_HERO_IMAGES_ICON_EXTENSION = "webp";
    public final static String CONSTANT_HERO_IMAGES_ICON_CONTENT_TYPE = "image/webp";

    public Resource getHeroImageFile(@NotBlank String heroName) {
        String modifiedHeroName = heroName.replaceAll(" ", "_");
        String filePath = CONSTANT_HERO_IMAGES_FOLDER + "/" + modifiedHeroName + CONSTANT_HERO_IMAGES_ICON_POSTFIX + "." + CONSTANT_HERO_IMAGES_ICON_EXTENSION;
        Resource imageRc = new ClassPathResource(filePath);
        if (!imageRc.exists()) {
            throw new NotFoundException("Not found constant file for hero image by path " + modifiedHeroName);
        }
        return imageRc;
    }
}
