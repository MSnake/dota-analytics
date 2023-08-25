package com.analytics.dota.db.dao;

import com.analytics.dota.db.model.ProTeamOfficialPickBan;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface ProTeamOfficialPickBanRepository extends JpaRepository<ProTeamOfficialPickBan, String> {

    List<ProTeamOfficialPickBan> findByProTeamOfficialMatchId(String proTeamOfficialMatchId);

    Optional<ProTeamOfficialPickBan> findByProTeamOfficialMatchIdAndProTeamIdAndIsPickAndHeroId(String proTeamOfficialMatchId,
                                                                                                String proTeamId, Boolean isPick, String heroId);
}
