package com.analytics.dota.service.processing.upload;

import com.analytics.dota.config.opendota.OpenDotaConfiguration;
import com.analytics.dota.db.model.Item;
import com.analytics.dota.mapper.ItemModelMapper;
import com.analytics.dota.model.ProcessingDataType;
import com.analytics.dota.model.opendota.ItemInfo;
import com.analytics.dota.service.ItemService;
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
public class ItemsProcessingService extends OpenDotaDataProcessing {

    private final OpenDotaConfiguration openDotaConfiguration;
    private final ItemService itemService;
    private final ItemModelMapper itemModelMapper;

    public ItemsProcessingService(OpenDotaClientService openDotaClientService, OpenDotaMapperHelper openDotaMapperHelper,
                                  OpenDotaConfiguration openDotaConfiguration, ItemService itemService, ItemModelMapper itemModelMapper) {
        super(openDotaClientService, openDotaMapperHelper);
        this.openDotaConfiguration = openDotaConfiguration;
        this.itemService = itemService;
        this.itemModelMapper = itemModelMapper;
    }

    @Override
    public ProcessingDataType getType() {
        return ProcessingDataType.ITEM;
    }

    @Override
    public void execute() {
        Map<String, ItemInfo> allItems = openDotaClientService.getAllItemsInfo();
        allItems.keySet().forEach(key -> {
            ItemInfo itemInfo = allItems.get(key);
            if (itemService.existsItemByItemId(itemInfo.getId())) {
                Item founded = itemService.findByItemId(itemInfo.getId())
                        .orElseThrow(() -> new NotFoundException("ItemsProcessingService::execute not found item by item id = " + itemInfo.getId()));
                Item item = itemModelMapper.itemInfoToItem(itemInfo);
                item.setId(founded.getId());
                item.setImageId(founded.getImageId());
                updateImageUrl(item);
                if (!StringUtils.hasText(item.getName())) {
                    item.setName(key);
                    log.warn("empty item name: {}", itemInfo);
                }
                itemService.update(item);
            } else {
                Item item = itemModelMapper.itemInfoToItem(itemInfo);
                updateImageUrl(item);
                if (!StringUtils.hasText(item.getName())) {
                    item.setName(key);
                    log.warn("empty item name: {}", itemInfo);
                }
                itemService.create(item);
            }
        });
    }

    private void updateImageUrl(Item item) {
        if (StringUtils.hasText(item.getImageUrl())) {
            item.setImageUrl(openDotaConfiguration.url() + item.getImageUrl());
        } else {
            log.warn("empty item image url in item: {}", item.getName());
        }
    }
}
