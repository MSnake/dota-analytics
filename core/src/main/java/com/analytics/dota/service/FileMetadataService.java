package com.analytics.dota.service;

import com.analytics.dota.db.dao.FileMetadataRepository;
import com.analytics.dota.db.model.FileMetadata;
import com.analytics.dota.mapper.updater.ModelUpdater;
import com.analytics.dota.utils.NotFoundException;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
@Slf4j
public class FileMetadataService extends BaseEntityService {

    private final FileMetadataRepository repository;
    private final ModelUpdater updater;

    @Transactional
    public FileMetadata create(@NotNull FileMetadata data) {
        data.setCreateDate(LocalDateTime.now());
        data.setModifDate(LocalDateTime.now());
        log.debug("ItemService::create {}", data);
        return repository.saveAndFlush(data);
    }

    @Transactional
    public FileMetadata update(@NotNull FileMetadata data) {
        FileMetadata founded = repository.getReferenceById(data.getId());
        updater.fileMetadata(founded, data);
        log.debug("ItemService::update {}", data);
        return repository.saveAndFlush(founded);
    }

    public FileMetadata getById(@NotBlank String id) {
        return repository.findById(id).orElseThrow(() -> new NotFoundException("Not found file metadata by id = " + id));
    }

    @Transactional
    public void remove(@NotBlank String id) {
        repository.deleteById(id);
    }
}
