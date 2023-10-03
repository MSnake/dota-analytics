package com.analytics.dota.db.dao;

import com.analytics.dota.db.model.ProTeamRoster;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface ProTeamRosterRepository extends JpaRepository<ProTeamRoster, String> {

    Optional<ProTeamRoster> findByProTeamIdAndProPlayerId(@NotBlank String proTeamId, @NotBlank String proPlayerId);

    List<ProTeamRoster> findByProTeamIdAndActiveMember(@NotBlank String proTeamId, @NotNull Boolean activeMember);

    List<ProTeamRoster> findByProTeamId(@NotBlank String proTeamId);

    List<ProTeamRoster> findByProPlayerIdIn(List<String> ids);
}
