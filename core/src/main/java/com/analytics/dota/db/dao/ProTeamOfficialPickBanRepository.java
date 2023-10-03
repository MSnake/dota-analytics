package com.analytics.dota.db.dao;

import com.analytics.dota.db.model.ProTeamOfficialPickBan;
import jakarta.validation.constraints.NotBlank;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface ProTeamOfficialPickBanRepository extends JpaRepository<ProTeamOfficialPickBan, String> {

    List<ProTeamOfficialPickBan> findByProTeamOfficialMatchId(@NotBlank String proTeamOfficialMatchId);

    Optional<ProTeamOfficialPickBan> findByProTeamOfficialMatchIdAndProTeamIdAndHeroId(@NotBlank String proTeamOfficialMatchId,
                                                                                       @NotBlank String proTeamId, @NotBlank String heroId);

    void deleteByProTeamOfficialMatchId(@NotBlank String proTeamOfficialMatchId);
}
