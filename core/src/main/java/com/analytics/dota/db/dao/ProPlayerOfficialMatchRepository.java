package com.analytics.dota.db.dao;

import com.analytics.dota.db.model.ProPlayerOfficialMatch;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface ProPlayerOfficialMatchRepository extends JpaRepository<ProPlayerOfficialMatch, String> {

    Optional<ProPlayerOfficialMatch> findByMatchId(@NotNull Long matchId);

    Optional<ProPlayerOfficialMatch> findByMatchIdAndProPlayerId(@NotNull Long matchId, @NotBlank String proPlayerId);

    void deleteByProTeamOfficialMatchId(@NotBlank String proTeamOfficialMatchId);

    List<ProPlayerOfficialMatch> findByProPlayerId(@NotBlank String proPlayerId);
}
