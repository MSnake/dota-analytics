package com.analytics.dota.db.dao;

import com.analytics.dota.db.model.ProTeamOfficialMatch;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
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

    @Query(value = "select tom.* from pro_team_official_match tom left join pro_player_official_match pom on pom.pro_team_official_match_id = tom.id " +
            "where pom.pro_team_official_match_id is null",
            countQuery = "select count(*) from pro_team_official_match tom left join pro_player_official_match pom on pom.pro_team_official_match_id = tom.id " +
                    "where pom.pro_team_official_match_id is null",
            nativeQuery = true)
    Page<ProTeamOfficialMatch> findWithoutProPlayerMatches(Pageable pageable);

    @Query(value = "select count(*) from pro_team_official_match tom left join pro_player_official_match pom on pom.pro_team_official_match_id = tom.id " +
            "where pom.pro_team_official_match_id is null", nativeQuery = true)
    Long countWithoutProPlayerMatches();
}
