package com.analytics.dota.db.dao;

import com.analytics.dota.db.model.ProTeamOfficialMatch;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ProTeamOfficialMatchRepository extends JpaRepository<ProTeamOfficialMatch, String> {
}
