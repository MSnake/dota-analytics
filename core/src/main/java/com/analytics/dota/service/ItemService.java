package com.analytics.dota.service;

import com.analytics.dota.db.dao.ItemRepository;
import com.analytics.dota.db.model.Item;
import com.analytics.dota.mapper.updater.ModelUpdater;
import com.analytics.dota.service.file.FileService;
import com.analytics.dota.utils.AnalyticsDotaException;
import com.analytics.dota.utils.NotFoundException;
import com.analytics.dota.utils.ValidationException;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.StringUtils;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
@Slf4j
public class ItemService extends BaseEntityService {

    private final ItemRepository repository;
    private final FileService fileService;
    private final ModelUpdater updater;

    @Transactional
    public Item create(@NotNull Item data) {
        Optional<Item> founded = findByItemId(data.getItemId());
        if (founded.isPresent()) {
            throw new AnalyticsDotaException("Item with item id " + data.getItemId() + " already created.");
        }
        data.setCreateDate(LocalDateTime.now());
        data.setModifDate(LocalDateTime.now());
        log.debug("ItemService::create {}", data);
        return repository.saveAndFlush(data);
    }

    @Transactional
    public Item update(@NotNull Item data) {
        Item founded = repository.getReferenceById(data.getId());
        validateFields(founded, data);
        if (StringUtils.hasText(founded.getImageId()) && !founded.getImageId().equalsIgnoreCase(data.getImageId())) {
            fileService.remove(founded.getImageId());
        }
        updater.item(founded, data);
        log.debug("ItemService::update {}", data);
        return repository.saveAndFlush(founded);
    }

    public Item getById(@NotBlank String id) {
        return repository.findById(id).orElseThrow(() -> new NotFoundException("Not found item by id = " + id));
    }

    public boolean existsItemByItemId(@NotNull Integer id) {
        return repository.existsItemByItemId(id);
    }

    public Optional<Item> findByItemId(@NotNull Integer id) {
        return repository.findByItemId(id);
    }

    public List<Item> findAll() {
        return repository.findAll();
    }

    public void remove(@NotBlank String id) {
        Item founded = getById(id);
        if (StringUtils.hasText(founded.getImageId())) {
            fileService.remove(founded.getImageId());
        }
        repository.deleteById(id);
    }

    public void validateFields(Item source, Item updated) {
        if (source.getItemId().intValue() != updated.getItemId().intValue()) {
            throw new ValidationException("Item id can't be changed.");
        }
    }
}
