package com.analytics.dota.service;

import com.analytics.dota.db.dao.MatchFormatRepository;
import com.analytics.dota.db.model.MatchFormat;
import com.analytics.dota.mapper.updater.ModelUpdater;
import com.analytics.dota.utils.AnalyticsDotaException;
import com.analytics.dota.utils.NotFoundException;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
@Slf4j
public class MatchFormatService extends BaseEntityService {

    private final MatchFormatRepository repository;
    private final ModelUpdater updater;

    @Transactional
    public MatchFormat create(@NotNull MatchFormat data) {
        Optional<MatchFormat> founded = findByName(data.getName());
        if (founded.isPresent()) {
            throw new AnalyticsDotaException("Match format with name " + data.getName() + " already created.");
        }
        data.setCreateDate(LocalDateTime.now());
        data.setModifDate(LocalDateTime.now());
        log.debug("MatchFormatService::create {}", data);
        return repository.saveAndFlush(data);
    }

    @Transactional
    public MatchFormat update(@NotNull MatchFormat data) {
        MatchFormat founded = repository.getReferenceById(data.getId());
        updater.matchFormat(founded, data);
        log.debug("MatchFormatService::update {}", data);
        return repository.saveAndFlush(founded);
    }

    public MatchFormat getById(@NotBlank String id) {
        return repository.findById(id).orElseThrow(() -> new NotFoundException("Not found match format by id = " + id));
    }

    public Optional<MatchFormat> findByName(@NotNull String name) {
        return repository.findByName(name);
    }

    public List<MatchFormat> findAll() {
        return repository.findAll();
    }

    public void remove(@NotBlank String id) {
        repository.deleteById(id);
    }
}
