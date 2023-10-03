package com.analytics.dota.db.dao;

import com.analytics.dota.db.model.ProTeamOfficialMatch;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface ProTeamOfficialMatchRepository extends JpaRepository<ProTeamOfficialMatch, String> {

    @Query("select min(matchId) from ProTeamOfficialMatch")
    Optional<Long> findMinMatchId();

    Optional<ProTeamOfficialMatch> findByMatchId(@NotNull Long matchId);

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

    @Query(value = "select tom.* from pro_team_official_match tom where (radiant_team_id = :firstId and dire_team_id = :secondId) " +
            "or  (radiant_team_id = :secondId and dire_team_id = :firstId)", nativeQuery = true)
    List<ProTeamOfficialMatch> findVersusHistory(@Param("firstId") @NotBlank String firstId, @Param("secondId") @NotBlank String secondId);

    @Query(value = "select tom.* from pro_team_official_match tom where radiant_team_id = :teamId or dire_team_id = :teamId ", nativeQuery = true)
    List<ProTeamOfficialMatch> findByTeamId(@Param("teamId") @NotBlank String teamId);
}
