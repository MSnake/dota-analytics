package com.analytics.dota.db.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalTime;

@Entity
@Table(name = "pro_team_statistic_view")
@Getter
@Setter
public class ProTeamStatistic {

    @Id
    @Column(name = "pro_team_id")
    private String proTeamId;

    @Column(name = "name")
    private String name;

    @Column(name = "tag")
    private String tag;

    @Column(name = "logo_url")
    private String logoUrl;

    @Column(name = "image_id")
    private String imageId;

    @Column(name = "rating")
    private Double rating;

    @Column(name = "all_win_rate")
    private Double allWinRate;

    @Column(name = "all_win")
    private Integer allWin;

    @Column(name = "all_losses")
    private Integer allLosses;

    @Column(name = "processed_matches")
    private Integer processedMatches;

    @Column(name = "radiant_match_count")
    private Integer radiantMatchCount;

    @Column(name = "dire_match_count")
    private Integer direMatchCount;

    @Column(name = "radiant_win_count")
    private Integer radiantWinCount;

    @Column(name = "dire_win_count")
    private Integer direWinCount;

    @Column(name = "current_radiant_win_rate")
    private Double currentRadiantWinRate;

    @Column(name = "current_dire_win_rate")
    private Double currentDireWinRate;

    @Column(name = "current_win_rate")
    private Double currentWinRate;

    @Column(name = "avg_radiant_first_blood_time")
    private LocalTime avgRadiantFirstBloodTime;

    @Column(name = "avg_dire_first_blood_time")
    private LocalTime avgDireFirstBloodTime;

    @Column(name = "avg_first_blood_time")
    private LocalTime avgFirstBloodTime;

    @Column(name = "avg_radiant_duration")
    private LocalTime avgRadiantDuration;

    @Column(name = "avg_dire_duration")
    private LocalTime avgDireDuration;

    @Column(name = "avg_duration")
    private LocalTime avgDuration;

    @Column(name = "avg_apm")
    private Double avgApm;

    @Column(name = "avg_level")
    private Double avgLevel;

    @Column(name = "sum_buyback_count")
    private Integer sumBuybackCount;

    @Column(name = "avg_buyback_count")
    private Double avgBuybackCount;

    @Column(name = "avg_kills")
    private Double avgKills;

    @Column(name = "kills_per_minute")
    private Double killsPerMinute;

    @Column(name = "avg_death")
    private Double avgDeath;

    @Column(name = "deaths_per_minute")
    private Double deathsPerMinute;

    @Column(name = "avg_assists")
    private Double avgAssists;

    @Column(name = "avg_kda")
    private Double avgKda;

    @Column(name = "avg_last_hits")
    private Double avgLastHits;

    @Column(name = "avg_denies")
    private Double avgDenies;

    @Column(name = "sum_camps_stacked")
    private Integer sumCampsStacked;

    @Column(name = "avg_camps_stacked")
    private Double avgCampsStacked;

    @Column(name = "sum_creeps_stacked")
    private Integer sumCreepsStacked;

    @Column(name = "avg_creeps_stacked")
    private Double avgCreepsStacked;

    @Column(name = "avg_stun_duration")
    private Double avgStunDuration;

    @Column(name = "avg_total_xp")
    private Double avgTotalXp;

    @Column(name = "avg_xpm")
    private Double avgXpm;

    @Column(name = "avg_net_worth")
    private Double avgNetWorth;

    @Column(name = "avg_gpm")
    private Double avgGpm;

    @Column(name = "avg_hero_damage")
    private Double avgHeroDamage;

    @Column(name = "avg_hero_healing")
    private Double avgHeroHealing;

    @Column(name = "avg_tower_damage")
    private Double avgTowerDamage;

    @Column(name = "sum_rune_pickups")
    private Integer sumRunePickups;

    @Column(name = "avg_rune_pickups")
    private Double avgRunePickups;

    @Column(name = "sum_observer_placed")
    private Integer sumObserverPlaced;

    @Column(name = "avg_observer_placed")
    private Double avgObserverPlaced;

    @Column(name = "sum_sentry_placed")
    private Integer sumSentryPlaced;

    @Column(name = "avg_sentry_placed")
    private Double avgSentryPlaced;

    @Column(name = "sum_lane_kills")
    private Integer sumLaneKills;

    @Column(name = "avg_lane_kills")
    private Double avgLaneKills;

    @Column(name = "sum_neutral_kills")
    private Integer sumNeutralKills;

    @Column(name = "avg_neutral_kills")
    private Double avgNeutralKills;

    @Column(name = "sum_ancient_kills")
    private Integer sumAncientKills;

    @Column(name = "avg_ancient_kills")
    private Double avgAncientKills;

    @Column(name = "sum_roshan_kills")
    private Integer sumRoshanKills;

    @Column(name = "avg_roshan_kills")
    private Double avgRoshanKills;

    @Column(name = "sum_courier_kills")
    private Integer sumCourierKills;

    @Column(name = "avg_courier_kills")
    private Double avgCourierKills;

    @Column(name = "sum_observer_kills")
    private Integer sumObserverKills;

    @Column(name = "avg_observer_kills")
    private Double avgObserverKills;

    @Column(name = "sum_sentry_kills")
    private Integer sumSentryKills;

    @Column(name = "avg_sentry_kills")
    private Double avgSentryKills;

    @Column(name = "sum_tower_kills")
    private Integer sumTowerKills;

    @Column(name = "avg_tower_kills")
    private Double avgTowerKills;

    @Column(name = "sum_barack_kills")
    private Integer sumBarackKills;

    @Column(name = "avg_barack_kills")
    private Double avgBarackKills;

    @Column(name = "sum_taked_first_blood")
    private Integer sumTakedFirstBlood;

    @Column(name = "taked_first_blood_rate")
    private Double takedFirstBloodRate;

    @Column(name = "sum_taked_first_roshan")
    private Integer sumTakedFirstRoshan;

    @Column(name = "taked_first_roshan_rate")
    private Double takedFirstRoshanRate;

    @Column(name = "sum_taked_first_tower")
    private Integer sumTakedFirstTower;

    @Column(name = "taked_first_tower_rate")
    private Double takedFirstTowerRate;

    @Column(name = "sum_snitched_aegis")
    private Integer sumSnitchedAegis;

    @Column(name = "snitched_aegis_rate")
    private Double snitchedAegisRate;
}
