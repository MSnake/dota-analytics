package com.analytics.dota.service;

import com.analytics.dota.db.dao.MatchCalendarRepository;
import com.analytics.dota.db.model.MatchCalendar;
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

@Service
@RequiredArgsConstructor
@Slf4j
public class MatchCalendarService extends BaseEntityService {

    private final MatchCalendarRepository repository;
    private final ModelUpdater updater;

    @Transactional
    public MatchCalendar create(@NotNull MatchCalendar data) {
        List<MatchCalendar> sameMatches = findSameMatches(data.getFirstTeamId(), data.getSecondTeamId(), data.getEventId(), data.getEventDate());
        if (!sameMatches.isEmpty()) {
            throw new AnalyticsDotaException("Match calendar with first team id = " + data.getFirstTeamId() +
                    ", second team id = " + data.getSecondTeamId() + ", event id = " + data.getEventId() +
                    ", event date = " + data.getEventDate() + " already created.");
        }
        data.setCreateDate(LocalDateTime.now());
        data.setModifDate(LocalDateTime.now());
        log.debug("MatchCalendarService::create {}", data);
        return repository.saveAndFlush(data);
    }

    @Transactional
    public MatchCalendar update(@NotNull MatchCalendar data) {
        MatchCalendar founded = repository.getReferenceById(data.getId());
        updater.matchCalendar(founded, data);
        log.debug("MatchCalendarService::update {}", data);
        return repository.saveAndFlush(founded);
    }

    public MatchCalendar getById(@NotBlank String id) {
        return repository.findById(id).orElseThrow(() -> new NotFoundException("Not found match calendar by id = " + id));
    }

    public List<MatchCalendar> findMatchesForTeam(@NotNull String teamId) {
        return repository.findAllByFirstTeamIdOrSecondTeamId(teamId, teamId);
    }

    public List<MatchCalendar> findMatchesForTeamAndEventDateAfter(@NotNull String teamId, @NotNull LocalDateTime date) {
        return repository.findAllByFirstTeamIdOrSecondTeamIdAndEventDateAfter(teamId, teamId, date);
    }

    public List<MatchCalendar> findMatchesForEvent(@NotNull String eventId) {
        return repository.findAllByEventId(eventId);
    }

    public List<MatchCalendar> findMatchesForEventAndEventDateAfter(@NotNull String eventId, @NotNull LocalDateTime date) {
        return repository.findAllByEventIdAndEventDateAfter(eventId, date);
    }

    public List<MatchCalendar> findMatchesAfterDate(@NotNull LocalDateTime date) {
        return repository.findAllByEventDateAfter(date);
    }

    public List<MatchCalendar> findSameMatches(@NotNull String firstTeamId, @NotNull String secondTeamId, @NotNull String eventId, @NotNull LocalDateTime eventDate) {
        return repository.findSameMatch(firstTeamId, secondTeamId, eventId, eventDate);
    }

    public List<MatchCalendar> findAll() {
        return repository.findAll();
    }

    public void remove(@NotBlank String id) {
        repository.deleteById(id);
    }
}
