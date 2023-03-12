package com.analytics.dota.service;

import com.analytics.dota.db.dao.HeroRepository;
import com.analytics.dota.db.model.Hero;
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
public class HeroService extends BaseEntityService {

    private final HeroRepository repository;
    private final ModelUpdater updater;

    public Hero create(Hero data) {
        data.setCreateDate(LocalDateTime.now());
        data.setModifDate(LocalDateTime.now());
        return repository.saveAndFlush(data);
    }

    public Hero update(Hero data) {
        Hero founded = repository.getReferenceById(data.getId());
        validateFields(founded, data);
        updater.hero(founded, data);
        return repository.saveAndFlush(founded);
    }

    public Hero findById(@NotBlank String id) {
        return repository.findById(id).orElseThrow(() -> new NotFoundException("Not found hero by id = " + id));
    }

    public Hero findByHeroId(@NotNull Integer id) {
        return repository.findByHeroId(id).orElseThrow(() -> new NotFoundException("Not found hero by hero id = " + id));
    }

    public boolean existsHeroByHeroId(@NotNull Integer id) {
        return repository.existsHeroByHeroId(id);
    }

    public List<Hero> findAll() {
        return repository.findAll();
    }

    public void remove(@NotBlank String id) {
        repository.deleteById(id);
    }

    public void validateFields(Hero source, Hero updated){
        if (source.getHeroId() != updated.getHeroId()) {
            throw new ValidationException("Hero id can't be changed.");
        }
    }

}
