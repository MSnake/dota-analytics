package com.analytics.dota.db.dao;

import com.analytics.dota.db.model.ProPlayerStatistic;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ProPlayerStatisticRepository extends JpaRepository<ProPlayerStatistic, String> {
}
