package com.analytics.dota.service;

import com.analytics.dota.db.dao.HeroRepository;
import com.analytics.dota.db.model.Hero;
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
public class HeroService extends BaseEntityService {

    private final HeroRepository repository;
    private final FileService fileService;
    private final ModelUpdater updater;

    @Transactional
    public Hero create(@NotNull Hero data) {
        Optional<Hero> founded = findByHeroId(data.getHeroId());
        if (founded.isPresent()) {
            throw new AnalyticsDotaException("Hero with hero id " + data.getHeroId() + " already created.");
        }
        data.setCreateDate(LocalDateTime.now());
        data.setModifDate(LocalDateTime.now());
        log.debug("HeroService::create {}", data);
        return repository.saveAndFlush(data);
    }

    @Transactional
    public Hero update(@NotNull Hero data) {
        Hero founded = repository.getReferenceById(data.getId());
        validateFields(founded, data);
        if (StringUtils.hasText(founded.getImageId()) && !founded.getImageId().equalsIgnoreCase(data.getImageId())) {
            fileService.remove(founded.getImageId());
        }
        updater.hero(founded, data);
        log.debug("HeroService::update {}", data);
        return repository.saveAndFlush(founded);
    }

    public Hero getById(@NotBlank String id) {
        return repository.findById(id).orElseThrow(() -> new NotFoundException("Not found hero by id = " + id));
    }

    public Optional<Hero> findByHeroId(@NotNull Integer id) {
        return repository.findByHeroId(id);
    }

    public boolean existsHeroByHeroId(@NotNull Integer id) {
        return repository.existsHeroByHeroId(id);
    }

    public List<Hero> findAll() {
        return repository.findAll();
    }

    public void remove(@NotBlank String id) {
        Hero founded = getById(id);
        if (StringUtils.hasText(founded.getImageId())) {
            fileService.remove(founded.getImageId());
        }
        repository.deleteById(id);
    }

    public void validateFields(Hero source, Hero updated) {
        if (source.getHeroId().intValue() != updated.getHeroId().intValue()) {
            throw new ValidationException("Hero id can't be changed.");
        }
    }

}
