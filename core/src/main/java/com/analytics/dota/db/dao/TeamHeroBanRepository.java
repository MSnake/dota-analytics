package com.analytics.dota.db.dao;

import com.analytics.dota.db.model.TeamHeroBan;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface TeamHeroBanRepository extends JpaRepository<TeamHeroBan, String> {
}
