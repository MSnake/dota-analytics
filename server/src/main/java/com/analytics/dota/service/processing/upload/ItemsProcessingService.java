package com.analytics.dota.service.processing.upload;

import com.analytics.dota.db.model.Item;
import com.analytics.dota.mapper.ModelMapper;
import com.analytics.dota.model.ProcessingDataType;
import com.analytics.dota.model.opendota.ItemInfo;
import com.analytics.dota.service.ItemService;
import com.analytics.dota.service.opendota.OpenDotaClientService;
import com.analytics.dota.service.opendota.OpenDotaMapperHelper;
import com.analytics.dota.service.processing.OpenDotaDataProcessing;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

import java.util.Map;

@Service
@Slf4j
public class ItemsProcessingService extends OpenDotaDataProcessing {

    private final ItemService itemService;

    public ItemsProcessingService(OpenDotaClientService openDotaClientService, OpenDotaMapperHelper openDotaMapperHelper,
                                  ModelMapper mapper, ItemService itemService) {
        super(openDotaClientService, openDotaMapperHelper, mapper);
        this.itemService = itemService;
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
                Item founded = itemService.findByItemId(itemInfo.getId()).get();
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
}
