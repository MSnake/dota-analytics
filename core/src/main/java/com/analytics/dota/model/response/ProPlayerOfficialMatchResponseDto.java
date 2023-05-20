package com.analytics.dota.model.response;

import jakarta.persistence.Column;
import jakarta.persistence.Id;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.annotations.UuidGenerator;

import java.time.LocalDateTime;
import java.time.LocalTime;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class ProPlayerOfficialMatchResponseDto {

    /**
     * Базовые параметры матча
     */
    @NotBlank
    private String id;
    @NotNull
    private Long matchId;
    @NotBlank
    private String proTeamOfficialMatchId;
    @NotBlank
    private Long accountId;
    @NotBlank
    private String proPlayerId;
    @NotBlank
    private String heroId;
    private LocalDateTime matchDate;
    private LocalTime duration;
    private Boolean radiantTeam;

    private Boolean randomed;
    private Boolean repicked;
    private Boolean winPredict;
    /**
     * Выйграл/проиграл
     */
    private Boolean win;

    /**
     * Технические параметры
     */
    private Short patch;
    private Short gameMode;
    private Short lobbyType;
    private Short partySize;
    private Short region;
    private Short rankTier;
    private Short ping;
    private Short apm;

    /**
     * Метрики игры игрока
     */
    private Short level;
    private Boolean takedFirstBlood;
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
    private Short xpm;
    private Integer netWorth;
    private Short gpm;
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
    private Integer item0;
    private Integer item1;
    private Integer item2;
    private Integer item3;
    private Integer item4;
    private Integer item5;
    private Integer itemNeutral;

    private Boolean takedFirstTower;
    private Boolean takedFirstRoshan;
    private Boolean snitchedAegis;
    private Short barackKills;

    @NotNull
    private LocalDateTime createDate;
    @NotNull
    private LocalDateTime modifDate;
}
