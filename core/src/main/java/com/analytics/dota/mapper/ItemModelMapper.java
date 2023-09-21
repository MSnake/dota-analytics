package com.analytics.dota.mapper;

import com.analytics.dota.db.model.Item;
import com.analytics.dota.model.opendota.ItemInfo;
import com.analytics.dota.model.request.ItemRequestDto;
import com.analytics.dota.model.response.ItemResponseDto;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.ReportingPolicy;

import java.time.LocalDateTime;
import java.time.LocalTime;

@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.IGNORE, imports = {LocalDateTime.class, LocalTime.class})
public interface ItemModelMapper extends BaseMapper {

    Item itemRequestDtoToItem(ItemRequestDto itemRequestDto);

    ItemRequestDto itemToItemRequestDto(Item item);

    ItemResponseDto itemToItemResponseDto(Item item);

    @Mapping(target = "itemId", source = "itemInfo.id")
    @Mapping(target = "name", source = "itemInfo.dname")
    @Mapping(target = "imageUrl", source = "itemInfo.img")
    @Mapping(target = "id", ignore = true)
    Item itemInfoToItem(ItemInfo itemInfo);
}
