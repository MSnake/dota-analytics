package com.analytics.dota.db.dao;

import com.analytics.dota.db.model.ProPlayerOfficialMatch;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface ProPlayerOfficialMatchRepository extends JpaRepository<ProPlayerOfficialMatch, String> {

    Optional<ProPlayerOfficialMatch> findByMatchId(Long matchId);

    Optional<ProPlayerOfficialMatch> findByMatchIdAndProPlayerId(Long matchId, String proPlayerId);
}
