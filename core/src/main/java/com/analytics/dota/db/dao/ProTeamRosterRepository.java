package com.analytics.dota.db.dao;

import com.analytics.dota.db.model.ProTeamRoster;
import jakarta.validation.constraints.NotBlank;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface ProTeamRosterRepository extends JpaRepository<ProTeamRoster, String> {

    Optional<ProTeamRoster> findByProTeamIdAndProPlayerId(@NotBlank String proTeamId, @NotBlank String proPlayerId);

    List<ProTeamRoster> findByProTeamIdAndActiveMember(String proTeamId, Boolean activeMember);
}
