package com.analytics.dota.db.dao;

import com.analytics.dota.db.model.ProTeamStatistic;
import com.analytics.dota.db.model.query.ProTeamPicksBansStatisticInfoRS;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ProTeamStatisticRepository extends JpaRepository<ProTeamStatistic, String> {

    @Query(value = """
            select ptopbhs.pro_team_id as proTeamId,
                   pt.name             as proTeamName,
                   pt.tag              as proTeamTag,
                   pt.logo_url         as proTeamLogoUrl,
                   pt.image_id         as proTeamImageId,
                   ptopbhs.hero_id     as heroId,
                   h.name              as heroName,
                   h.image_url         as heroImageUrl,
                   h.icon_url          as heroIconUrl,
                   h.image_id          as heroImageId,
                   ptopbhs.is_pick     as isPick,
                   ptopbhs.count       as count
            from (select ptopb.pro_team_id,
                         ptopb.hero_id,
                         ptopb.is_pick,
                         count(ptopb.hero_id) as count
                  from pro_team_official_pick_ban ptopb
                  where ptopb.pro_team_id = :proTeamId and ptopb.is_pick = :isPick
                  group by ptopb.pro_team_id, ptopb.hero_id, ptopb.is_pick) ptopbhs
                     left join pro_team pt on pt.id = ptopbhs.pro_team_id
                     left join hero h on h.id = ptopbhs.hero_id
            order by ptopbhs.count desc
            limit :topCount
            """, nativeQuery = true)
    List<ProTeamPicksBansStatisticInfoRS> findProTeamPickBansStatistic(@Param("proTeamId") @NotBlank String proTeamId, @Param("isPick") @NotNull Boolean isPick, @Param("topCount") @NotNull Integer topCount);
}
