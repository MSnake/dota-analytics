package com.analytics.dota.service;

import com.analytics.dota.db.dao.ProPlayerOfficialMatchRepository;
import com.analytics.dota.db.model.ProPlayerOfficialMatch;
import com.analytics.dota.mapper.updater.ModelUpdater;
import com.analytics.dota.utils.AnalyticsDotaException;
import com.analytics.dota.utils.NotFoundException;
import com.analytics.dota.utils.ValidationException;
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
public class ProPlayerOfficialMatchService extends BaseEntityService {

    private final ProPlayerOfficialMatchRepository repository;
    private final ModelUpdater updater;

    @Transactional
    public ProPlayerOfficialMatch create(@NotNull ProPlayerOfficialMatch data) {
        Optional<ProPlayerOfficialMatch> founded = findByMatchIdAndProPlayerId(data.getMatchId(), data.getProPlayerId());
        if (founded.isPresent()) {
            throw new AnalyticsDotaException("Pro player official match with match id " + data.getMatchId() + " already created.");
        }
        data.setCreateDate(LocalDateTime.now());
        data.setModifDate(LocalDateTime.now());
        log.debug("ProPlayerOfficialMatchService::create {}", data);
        return repository.saveAndFlush(data);
    }

    @Transactional
    public ProPlayerOfficialMatch update(@NotNull ProPlayerOfficialMatch data) {
        ProPlayerOfficialMatch founded = repository.getReferenceById(data.getId());
        validateFields(founded, data);
        updater.proPlayerOfficialMatch(founded, data);
        log.debug("ProPlayerOfficialMatchService::update {}", data);
        return repository.saveAndFlush(founded);
    }

    public ProPlayerOfficialMatch getById(@NotBlank String id) {
        return repository.findById(id).orElseThrow(() -> new NotFoundException("Not found pro player official match by id = " + id));
    }

    public Optional<ProPlayerOfficialMatch> findByMatchId(@NotNull Long matchId) {
        return repository.findByMatchId(matchId);
    }

    public List<ProPlayerOfficialMatch> findByProPlayerId(@NotBlank String proPlayerId) {
        return repository.findByProPlayerId(proPlayerId);
    }

    public Optional<ProPlayerOfficialMatch> findByMatchIdAndProPlayerId(@NotNull Long matchId, @NotNull String proPlayerId) {
        return repository.findByMatchIdAndProPlayerId(matchId, proPlayerId);
    }

    public void remove(@NotBlank String id) {
        repository.deleteById(id);
    }

    public void removeByMatchId(@NotBlank String matchId) {
        repository.deleteByProTeamOfficialMatchId(matchId);
    }

    public void validateFields(ProPlayerOfficialMatch source, ProPlayerOfficialMatch updated) {
        if (source.getMatchId().longValue() != updated.getMatchId().longValue()) {
            throw new ValidationException("Match id can't be changed.");
        }
    }
}
