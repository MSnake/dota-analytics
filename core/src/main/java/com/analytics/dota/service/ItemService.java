package com.analytics.dota.service;

import com.analytics.dota.db.dao.ItemRepository;
import com.analytics.dota.db.dao.ProTeamRepository;
import com.analytics.dota.db.model.Hero;
import com.analytics.dota.db.model.Item;
import com.analytics.dota.db.model.ProTeam;
import com.analytics.dota.mapper.ModelUpdater;
import com.analytics.dota.utils.NotFoundException;
import com.analytics.dota.utils.ValidationException;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class ItemService extends BaseEntityService {

    private final ItemRepository repository;
    private final ModelUpdater updater;

    public Item create(Item data) {
        data.setCreateDate(LocalDateTime.now());
        data.setModifDate(LocalDateTime.now());
        return repository.saveAndFlush(data);
    }

    public Item update(Item data) {
        Item founded = repository.getReferenceById(data.getId());
        validateFields(founded, data);
        updater.item(founded, data);
        return repository.saveAndFlush(founded);
    }

    public Item findById(@NotBlank String id) {
        return repository.findById(id).orElseThrow(() -> new NotFoundException("Not found item by id = " + id));
    }

    public boolean existsItemByItemId(@NotNull Integer id) {
        return repository.existsItemByItemId(id);
    }
    public Item findByItemId(@NotNull Integer id) {
        return repository.findByItemId(id).orElseThrow(() -> new NotFoundException("Not found item by item id = " + id));
    }

    public List<Item> findAll() {
        return repository.findAll();
    }

    public void remove(@NotBlank String id) {
        repository.deleteById(id);
    }

    public void validateFields(Item source, Item updated){
        if (source.getItemId() != updated.getItemId()) {
            throw new ValidationException("Item id can't be changed.");
        }
    }
}
