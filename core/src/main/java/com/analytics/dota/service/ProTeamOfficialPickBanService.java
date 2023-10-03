package com.analytics.dota.service;

import com.analytics.dota.db.dao.ProTeamOfficialPickBanRepository;
import com.analytics.dota.db.model.ProTeamOfficialPickBan;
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
public class ProTeamOfficialPickBanService extends BaseEntityService {

    private final ProTeamOfficialPickBanRepository repository;
    private final ModelUpdater updater;

    @Transactional
    public ProTeamOfficialPickBan create(@NotNull ProTeamOfficialPickBan data) {
        Optional<ProTeamOfficialPickBan> founded = findTheSame(data.getProTeamOfficialMatchId(), data.getProTeamId(), data.getHeroId());
        if (founded.isPresent()) {
            throw new AnalyticsDotaException("Pro team official match hero pick ban for pro team official match " + data.getProTeamOfficialMatchId() +
                    " team " + data.getProTeamId() + " hero id " + data.getHeroId() + " already created.");
        }
        data.setCreateDate(LocalDateTime.now());
        data.setModifDate(LocalDateTime.now());
        log.debug("ProTeamOfficialPickBanService::create {}", data);
        return repository.saveAndFlush(data);
    }

    @Transactional
    public ProTeamOfficialPickBan update(@NotNull ProTeamOfficialPickBan data) {
        ProTeamOfficialPickBan founded = repository.getReferenceById(data.getId());
        validateFields(founded, data);
        updater.proTeamOfficialPickBan(founded, data);
        log.debug("ProTeamOfficialPickBanService::update {}", founded);
        return repository.saveAndFlush(founded);
    }

    public ProTeamOfficialPickBan getById(@NotBlank String id) {
        return repository.findById(id).orElseThrow(() -> new NotFoundException("Not found pro team official pick ban by id = " + id));
    }

    public List<ProTeamOfficialPickBan> findByProTeamOfficialMatchId(@NotNull String proTeamOfficialMatchId) {
        return repository.findByProTeamOfficialMatchId(proTeamOfficialMatchId);
    }

    public Optional<ProTeamOfficialPickBan> findTheSame(@NotNull String proTeamOfficialMatchId, @NotNull String proTeamId, @NotNull String heroId) {
        return repository.findByProTeamOfficialMatchIdAndProTeamIdAndHeroId(proTeamOfficialMatchId, proTeamId, heroId);
    }

    public void remove(@NotBlank String id) {
        repository.deleteById(id);
    }

    public void removeByMatchId(@NotBlank String matchId) {
        repository.deleteByProTeamOfficialMatchId(matchId);
    }

    public void validateFields(ProTeamOfficialPickBan source, ProTeamOfficialPickBan updated) {
        if (source.getProTeamOfficialMatchId().equalsIgnoreCase(updated.getProTeamOfficialMatchId())) {
            throw new ValidationException("Pro team official match id can't be changed.");
        }
        if (source.getProTeamId().equalsIgnoreCase(updated.getProTeamId())) {
            throw new ValidationException("Pro team id can't be changed.");
        }
    }
}
