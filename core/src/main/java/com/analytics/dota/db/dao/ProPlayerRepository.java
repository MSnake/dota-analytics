package com.analytics.dota.db.dao;

import com.analytics.dota.db.model.ProPlayer;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ProPlayerRepository extends JpaRepository<ProPlayer, String> {
}
