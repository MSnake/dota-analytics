package com.analytics.dota.db.dao;

import com.analytics.dota.db.model.ProPlayerStatistic;
import com.analytics.dota.db.model.query.ProPlayerHeroStatInfoRS;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ProPlayerStatisticRepository extends JpaRepository<ProPlayerStatistic, String> {

    @Query(value = """
            select ppomgh.pro_player_id as proPlayerId,
            ppomgh.hero_id                     as heroId,
            ppomgh.match_count                 as matchCount,
            ppomgh.win_count                   as winCount,
            ppomgh.lose_count                  as loseCount,
            ppomgh.win_rate                    as winRate,
            h.name                             as heroName,
            h.image_url                        as imageUrl,
            h.icon_url                         as iconUrl,
            h.image_id                         as imageId
            from (select ppom.pro_player_id,
                         ppom.hero_id,
                         count(ppom.hero_id)                                                                                  as match_count,
                         sum(case when ppom.is_win = true then 1 else 0 end)                                                  as win_count,
                         sum(case when ppom.is_win = false then 1 else 0 end)                                                 as lose_count,
                         round(cast(sum(case when ppom.is_win = true then 1 else 0 end) as numeric) / count(ppom.hero_id), 2) as win_rate
                  from pro_player_official_match ppom
                  where pro_player_id = :proPlayerId
                  group by pro_player_id, hero_id) ppomgh
                     left join hero h on h.id = ppomgh.hero_id
            order by match_count desc
            limit :topCount
            """, nativeQuery = true)
    List<ProPlayerHeroStatInfoRS> findPlayerHeroesStatistic(@Param("proPlayerId") @NotBlank String proPlayerId, @Param("topCount") @NotNull Integer topCount);
}
