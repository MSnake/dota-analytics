package com.analytics.dota.mapper;

import com.analytics.dota.db.model.*;
import com.analytics.dota.model.opendota.HeroInfo;
import com.analytics.dota.model.opendota.ItemInfo;
import com.analytics.dota.model.request.*;
import com.analytics.dota.model.response.*;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.ReportingPolicy;

import java.time.LocalDateTime;

@Mapper(
        componentModel = "spring",
        unmappedTargetPolicy = ReportingPolicy.IGNORE,
        imports = {LocalDateTime.class}
)
public interface ModelMapper {

    // ProTeam Mappers
    ProTeam proTeamRequestDtoToProTeam(ProTeamRequestDto proTeamRequestDto);

    ProTeamRequestDto proTeamToProTeamRequestDto(ProTeam proTeam);

    ProTeamResponseDto proTeamToProTeamResponseDto(ProTeam proTeam);

    // ProPlayer Mappers
    ProPlayer proPlayerRequestDtoToProPlayer(ProPlayerRequestDto proPlayer);

    ProPlayerRequestDto proPlayerToProPlayerRequestDto(ProPlayer proPlayer);

    ProPlayerResponseDto proPlayerToProPlayerResponseDto(ProPlayer proPlayer);

    // ProTeamRoster Mappers
    ProTeamRoster proTeamRosterRequestDtoToProTeamRoster(ProTeamRosterRequestDto proTeamRosterRequestDto);

    ProTeamRosterRequestDto proTeamRosterToProTeamRosterRequestDto(ProTeamRoster proTeamRoster);

    ProTeamRosterResponseDto proTeamRosterToProTeamRosterResponseDto(ProTeamRoster proTeamRoster);

    // Item Mappers
    Item itemRequestDtoToItem(ItemRequestDto itemRequestDto);

    ItemRequestDto itemToItemRequestDto(Item item);

    ItemResponseDto itemToItemResponseDto(Item item);

    @Mapping(target="itemId", source="itemInfo.id")
    @Mapping(target="name", source="itemInfo.dname")
    @Mapping(target="imageUrl", source="itemInfo.img")
    @Mapping(target = "id", ignore = true)
    Item itemInfoToItem(ItemInfo itemInfo);

    // Hero Mappers
    Hero heroRequestDtoToHero(HeroRequestDto heroRequestDto);

    HeroRequestDto heroToHeroRequestDto(Hero hero);

    HeroResponseDto heroToHeroResponseDto(Hero hero);

    @Mapping(target="heroId", source="heroInfo.id")
    @Mapping(target="name", source="heroInfo.localizedName")
    @Mapping(target="imageUrl", source="heroInfo.img")
    @Mapping(target="iconUrl", source="heroInfo.icon")
    @Mapping(target = "id", ignore = true)
    Hero heroInfoToHero(HeroInfo heroInfo);

    // ProTeamOfficialMatch Mappers
    ProTeamOfficialMatch proTeamOfficialMatchRequestDtoToProTeamOfficialMatch(ProTeamOfficialMatchRequestDto proTeamOfficialMatchRequestDto);

    ProTeamOfficialMatchRequestDto proTeamOfficialMatchToProTeamOfficialMatchRequestDto(ProTeamOfficialMatch proTeamOfficialMatch);

    ProTeamOfficialMatchResponseDto proTeamOfficialMatchToProTeamOfficialMatchResponseDto(ProTeamOfficialMatch proTeamOfficialMatch);

    // ProPlayerOfficialMatch Mappers
    ProPlayerOfficialMatch proPlayerOfficialMatchRequestDtoToProPlayerOfficialMatch(ProPlayerOfficialMatchRequestDto proPlayerOfficialMatchRequestDto);

    ProPlayerOfficialMatchRequestDto proPlayerOfficialMatchToProPlayerOfficialMatchRequestDto(ProPlayerOfficialMatch proPlayerOfficialMatch);

    ProPlayerOfficialMatchResponseDto proPlayerOfficialMatchToProPlayerOfficialMatchResponseDto(ProPlayerOfficialMatch proPlayerOfficialMatch);

}
