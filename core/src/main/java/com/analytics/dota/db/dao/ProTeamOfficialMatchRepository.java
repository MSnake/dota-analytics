package com.analytics.dota.db.dao;

import com.analytics.dota.db.model.ProTeamOfficialMatch;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface ProTeamOfficialMatchRepository extends JpaRepository<ProTeamOfficialMatch, String> {

    @Query("select min(matchId) from ProTeamOfficialMatch")
    Optional<Long> findMinMatchId();

    Optional<ProTeamOfficialMatch> findByMatchId(Long matchId);

    @Query("select max(matchId) from ProTeamOfficialMatch")
    Optional<Long> findMaxMatchId();
}
