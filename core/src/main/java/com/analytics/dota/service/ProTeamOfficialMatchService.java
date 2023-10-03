package com.analytics.dota.service;

import com.analytics.dota.db.dao.ProTeamOfficialMatchRepository;
import com.analytics.dota.db.model.ProTeamOfficialMatch;
import com.analytics.dota.mapper.updater.ModelUpdater;
import com.analytics.dota.utils.AnalyticsDotaException;
import com.analytics.dota.utils.NotFoundException;
import com.analytics.dota.utils.ValidationException;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
@Slf4j
public class ProTeamOfficialMatchService extends BaseEntityService {

    private final ProTeamOfficialMatchRepository repository;
    private final ProPlayerOfficialMatchService proPlayerOfficialMatchService;
    private final ProTeamOfficialPickBanService pickBanService;
    private final ModelUpdater updater;

    @Transactional
    public ProTeamOfficialMatch create(@NotNull ProTeamOfficialMatch data) {
        Optional<ProTeamOfficialMatch> founded = findByMatchId(data.getMatchId());
        if (founded.isPresent()) {
            throw new AnalyticsDotaException("Pro team official match with match id " + data.getMatchId() + " already created.");
        }
        data.setCreateDate(LocalDateTime.now());
        data.setModifDate(LocalDateTime.now());
        log.debug("ProTeamOfficialMatch::create {}", data);
        return repository.saveAndFlush(data);
    }

    @Transactional
    public ProTeamOfficialMatch update(@NotNull ProTeamOfficialMatch data) {
        ProTeamOfficialMatch founded = repository.getReferenceById(data.getId());
        validateFields(founded, data);
        updater.proTeamOfficialMatch(founded, data);
        log.debug("ProTeamOfficialMatch::update {}", founded);
        return repository.saveAndFlush(founded);
    }

    public ProTeamOfficialMatch getById(@NotBlank String id) {
        return repository.findById(id).orElseThrow(() -> new NotFoundException("Not found pro team official match by id = " + id));
    }

    public Optional<ProTeamOfficialMatch> findByMatchId(@NotNull Long matchId) {
        return repository.findByMatchId(matchId);
    }

    public Optional<Long> findMinMatchId() {
        return repository.findMinMatchId();
    }

    public Optional<Long> findMaxMatchId() {
        return repository.findMaxMatchId();
    }

    public Page<ProTeamOfficialMatch> getAllPageable(int size, int page) {
        return repository.findAll(PageRequest.of(page, size, Sort.by("matchDate")));
    }

    public Page<ProTeamOfficialMatch> findWithoutProPlayerMatches(int size, int page) {
        return repository.findWithoutProPlayerMatches(PageRequest.of(page, size, Sort.by("match_id")));
    }

    public Long countWithoutProPlayerMatches() {
        return repository.countWithoutProPlayerMatches();
    }

    @Transactional
    public void remove(@NotBlank String id) {
        pickBanService.removeByMatchId(id);
        proPlayerOfficialMatchService.removeByMatchId(id);
        repository.deleteById(id);
    }

    public List<ProTeamOfficialMatch> findVersusHistory(@NotBlank String firstId, @NotBlank String secondId) {
        return repository.findVersusHistory(firstId, secondId);
    }

    public List<ProTeamOfficialMatch> findByTeamId(@NotBlank String teamId) {
        return repository.findByTeamId(teamId);
    }


    public void validateFields(ProTeamOfficialMatch source, ProTeamOfficialMatch updated) {
        if (source.getMatchId().longValue() != updated.getMatchId().longValue()) {
            throw new ValidationException("Match id can't be changed.");
        }
    }
}
