package com.analytics.dota.model.response;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.sql.Time;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class ProTeamStatisticResponseDto {

    private String proTeamId;
    private String name;
    private String tag;
    private Double rating;
    private Double allWinRate;
    private Integer allWin;
    private Integer allLosses;
    private Integer processedMatches;
    private Integer radiantMatchCount;
    private Integer direMatchCount;
    private Integer radiantWinCount;
    private Integer direWinCount;
    private Double currentRadiantWinRate;
    private Double currentDireWinRate;
    private Double currentWinRate;
    private Time avgRadiantFirstBloodTime;
    private Time avgDireFirstBloodTime;
    private Time avgFirstBloodTime;
    private Time avgRadiantDuration;
    private Time avgDireDuration;
    private Time avgDuration;
    private Double avgApm;
    private Double avgLevel;
    private Integer sumBuybackCount;
    private Double avgBuybackCount;
    private Double avgKills;
    private Double avgDeath;
    private Double avgAssists;
    private Double avgKda;
    private Double avgLastHits;
    private Double avgDenies;
    private Integer sumCampsStacked;
    private Double avgCampsStacked;
    private Integer sumCreepsStacked;
    private Double avgCreepsStacked;
    private Double avgStunDuration;
    private Double avgTotalXp;
    private Double avgXpm;
    private Double avgNetWorth;
    private Double avgGpm;
    private Double avgHeroDamage;
    private Double avgHeroHealing;
    private Double avgTowerDamage;
    private Integer sumRunePickups;
    private Double avgRunePickups;
    private Integer sumObserverPlaced;
    private Double avgObserverPlaced;
    private Integer sumSentryPlaced;
    private Double avgSentryPlaced;
    private Integer sumLaneKills;
    private Double avgLaneKills;
    private Integer sumNeutralKills;
    private Double avgNeutralKills;
    private Integer sumAncientKills;
    private Double avgAncientKills;
    private Integer sumRoshanKills;
    private Double avgRoshanKills;
    private Integer sumCourierKills;
    private Double avgCourierKills;
    private Integer sumObserverKills;
    private Double avgObserverKills;
    private Integer sumSentryKills;
    private Double avgSentryKills;
    private Integer sumTowerKills;
    private Double avgTowerKills;
    private Integer sumBarackKills;
    private Double avgBarackKills;
    private Integer sumTakedFirstBlood;
    private Double takedFirstBloodRate;
    private Integer sumTakedFirstRoshan;
    private Double takedFirstRoshanRate;
    private Integer sumTakedFirstTower;
    private Double takedFirstTowerRate;
    private Integer sumSnitchedAegis;
    private Double snitchedAegisRate;
}
