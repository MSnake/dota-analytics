package com.analytics.dota.db.dao;

import com.analytics.dota.db.model.ProPlayer;
import jakarta.validation.constraints.NotNull;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface ProPlayerRepository extends JpaRepository<ProPlayer, String> {

    Optional<ProPlayer> findByAccountId(@NotNull Long accountId);

    Optional<ProPlayer> findBySteamId(@NotNull Long steamId);
}
