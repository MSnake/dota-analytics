package com.analytics.dota.db.dao;

import com.analytics.dota.db.model.ProTeamStatistic;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ProTeamStatisticRepository extends JpaRepository<ProTeamStatistic, String> {
}
