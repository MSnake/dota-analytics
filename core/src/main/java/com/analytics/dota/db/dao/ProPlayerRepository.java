package com.analytics.dota.db.dao;

import com.analytics.dota.db.model.ProPlayer;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface ProPlayerRepository extends JpaRepository<ProPlayer, String> {
    Optional<ProPlayer> findByAccountId(Integer accountId);
    Optional<ProPlayer> findBySteamId(Integer steamId);
}
