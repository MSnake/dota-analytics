package com.analytics.dota.mapper;

import com.analytics.dota.db.model.Hero;
import com.analytics.dota.model.opendota.HeroInfo;
import com.analytics.dota.model.request.HeroRequestDto;
import com.analytics.dota.model.response.HeroResponseDto;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.ReportingPolicy;

import java.time.LocalDateTime;
import java.time.LocalTime;

@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.IGNORE, imports = {LocalDateTime.class, LocalTime.class})
public interface HeroModelMapper {

    Hero heroRequestDtoToHero(HeroRequestDto heroRequestDto);

    HeroRequestDto heroToHeroRequestDto(Hero hero);

    HeroResponseDto heroToHeroResponseDto(Hero hero);

    @Mapping(target = "heroId", source = "heroInfo.id")
    @Mapping(target = "name", source = "heroInfo.localizedName")
    @Mapping(target = "imageUrl", source = "heroInfo.img")
    @Mapping(target = "iconUrl", source = "heroInfo.icon")
    @Mapping(target = "id", ignore = true)
    Hero heroInfoToHero(HeroInfo heroInfo);
}
