package com.analytics.dota.service;

import com.analytics.dota.db.dao.EventRepository;
import com.analytics.dota.db.model.Event;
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
public class EventService extends BaseEntityService {

    private final EventRepository repository;
    private final FileService fileService;
    private final ModelUpdater updater;

    @Transactional
    public Event create(@NotNull Event data) {
        Optional<Event> founded = findByEventId(data.getEventId());
        if (founded.isPresent()) {
            throw new AnalyticsDotaException("Event with event id " + data.getEventId() + " already created.");
        }
        data.setCreateDate(LocalDateTime.now());
        data.setModifDate(LocalDateTime.now());
        log.debug("EventService::create {}", data);
        return repository.saveAndFlush(data);
    }

    @Transactional
    public Event update(@NotNull Event data) {
        Event founded = repository.getReferenceById(data.getId());
        validateFields(founded, data);
        if (StringUtils.hasText(founded.getImageId()) && !founded.getImageId().equalsIgnoreCase(data.getImageId())) {
            fileService.remove(founded.getImageId());
        }
        updater.event(founded, data);
        log.debug("EventService::update {}", data);
        return repository.saveAndFlush(founded);
    }

    public Event getById(@NotBlank String id) {
        return repository.findById(id).orElseThrow(() -> new NotFoundException("Not found event by id = " + id));
    }

    public Optional<Event> findByEventId(@NotNull Integer id) {
        return repository.findByEventId(id);
    }

    public List<Event> findAll() {
        return repository.findAll();
    }

    public void remove(@NotBlank String id) {
        Event founded = getById(id);
        if (StringUtils.hasText(founded.getImageId())) {
            fileService.remove(founded.getImageId());
        }
        repository.deleteById(id);
    }

    public void validateFields(Event source, Event updated) {
        if (source.getEventId().intValue() != updated.getEventId().intValue()) {
            throw new ValidationException("Event id can't be changed.");
        }
    }

}
