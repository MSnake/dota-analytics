package com.analytics.dota.service;

import com.analytics.dota.db.dao.ProTeamRepository;
import com.analytics.dota.db.model.ProTeam;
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
public class ProTeamService extends BaseEntityService {

    private final ProTeamRepository repository;
    private final FileService fileService;
    private final ModelUpdater updater;

    @Transactional
    public ProTeam create(@NotNull ProTeam data) {
        Optional<ProTeam> founded = findByTeamId(data.getTeamId());
        if (founded.isPresent()) {
            throw new AnalyticsDotaException("Pro team with team id " + data.getTeamId() + " already created.");
        }
        data.setCreateDate(LocalDateTime.now());
        data.setModifDate(LocalDateTime.now());
        log.debug("ProTeamService::create {}", data);
        return repository.saveAndFlush(data);
    }

    @Transactional
    public ProTeam update(@NotNull ProTeam data) {
        ProTeam founded = repository.getReferenceById(data.getId());
        validateFields(founded, data);
        if (StringUtils.hasText(founded.getImageId()) && !founded.getImageId().equalsIgnoreCase(data.getImageId())) {
            fileService.remove(founded.getImageId());
        }
        updater.proTeam(founded, data);
        log.debug("ProTeamService::update {}", data);
        return repository.saveAndFlush(founded);
    }

    public ProTeam getById(@NotBlank String id) {
        return repository.findById(id).orElseThrow(() -> new NotFoundException("Not found pro team by id = " + id));
    }

    public Optional<ProTeam> findByTeamId(@NotNull Integer id) {
        return repository.findByTeamId(id);
    }

    public List<ProTeam> findAll() {
        return repository.findAll();
    }

    public void remove(@NotBlank String id) {
        ProTeam founded = getById(id);
        if (StringUtils.hasText(founded.getImageId())) {
            fileService.remove(founded.getImageId());
        }
        repository.deleteById(id);
    }

    public void validateFields(ProTeam source, ProTeam updated) {
        if (source.getTeamId().intValue() != updated.getTeamId().intValue()) {
            throw new ValidationException("Team id can't be changed.");
        }
    }
}
