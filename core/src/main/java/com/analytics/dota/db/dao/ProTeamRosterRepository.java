package com.analytics.dota.db.dao;

import com.analytics.dota.db.model.ProTeamRoster;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ProTeamRosterRepository extends JpaRepository<ProTeamRoster, String> {
}
