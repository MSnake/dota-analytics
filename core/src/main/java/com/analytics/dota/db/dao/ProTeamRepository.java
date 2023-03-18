package com.analytics.dota.db.dao;

import com.analytics.dota.db.model.ProTeam;
import jakarta.validation.constraints.NotNull;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface ProTeamRepository extends JpaRepository<ProTeam, String> {

    Optional<ProTeam> findByTeamId(@NotNull Integer teamId);
}
