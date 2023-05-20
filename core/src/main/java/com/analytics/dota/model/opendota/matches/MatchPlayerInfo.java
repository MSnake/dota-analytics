package com.analytics.dota.model.opendota.matches;

import com.fasterxml.jackson.annotation.JsonAlias;
import com.fasterxml.jackson.databind.PropertyNamingStrategies;
import com.fasterxml.jackson.databind.annotation.JsonNaming;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

import java.time.Instant;
import java.util.Map;

@Getter
@Setter
@ToString
@NoArgsConstructor
@JsonNaming(PropertyNamingStrategies.SnakeCaseStrategy.class)
public class MatchPlayerInfo {

    /**
     * Базовые параметры матча
     */
    private Long matchId;
    private Integer playerSlot;
    private Long accountId;
    private Integer heroId;
    private Instant startTime;
    private Long duration;
    @JsonAlias({"isRadiant"})
    private Boolean isRadiant;
    @JsonAlias({"randomed"})
    private Boolean randomed;
    @JsonAlias({"repicked"})
    private Boolean repicked;
    @JsonAlias({"pred_vict"})
    private Boolean predVict;

    /**
     * Выйграл/проиграл
     */
    private Boolean win;
    private Boolean lose;
    /**
     * Технические параметры
     */
    private Short patch;
    private Short gameMode;
    private Short lobbyType;
    private Short partySize;
    private Short partyId;
    private Short region;
    @JsonAlias({"rank_tier"})
    private Short rankTier;
    @JsonAlias({"pings"})
    private Short pings;
    @JsonAlias({"actions_per_min"})
    private Short actionsPerMin;

    /**
     * Метрики игры игрока
     */
    private Short level;
    private Boolean firstbloodClaimed;
    private Short buybackCount;

    private Short kills;
    private Short deaths;
    private Short assists;
    private Double kda;

    private Short lastHits;
    private Short denies;

    private Short campsStacked;
    private Short creepsStacked;

    private Double stuns;

    private Integer totalXp;
    private Short xpPerMin;
    private Integer netWorth;
    private Short goldPerMin;
    private Integer gold;
    private Integer goldSpent;

    /**
     * Нанесенный урон
     */
    private Integer heroDamage;
    private Integer heroHealing;
    private Integer towerDamage;

    /**
     * Подобранные руны
     */
    private Short runePickups;
    /**
     * Покупка/установка вардов
     */
    private Short purchaseTpscroll;
    private Short purchaseWardObserver;
    private Short purchaseWardSentry;
    private Short obsPlaced;
    private Short senPlaced;

    /**
     * Убийства
     */
    private Short laneKills;
    private Short neutralKills;
    private Short ancientKills;
    private Short necronomiconKills;
    private Short roshanKills;
    private Short courierKills;
    private Short observerKills;
    private Short sentryKills;
    private Short towerKills;

    /**
     * Финальные итемы
     */
    @JsonAlias({"item_0"})
    private Integer item0;
    @JsonAlias({"item_1"})
    private Integer item1;
    @JsonAlias({"item_2"})
    private Integer item2;
    @JsonAlias({"item_3"})
    private Integer item3;
    @JsonAlias({"item_4"})
    private Integer item4;
    @JsonAlias({"item_5"})
    private Integer item5;
    private Integer itemNeutral;

    private Map<String, Integer> purchase;
}
