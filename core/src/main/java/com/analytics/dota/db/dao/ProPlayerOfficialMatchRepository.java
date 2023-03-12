package com.analytics.dota.db.dao;

import com.analytics.dota.db.model.ProPlayerOfficialMatch;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ProPlayerOfficialMatchRepository extends JpaRepository<ProPlayerOfficialMatch, String> {


}
