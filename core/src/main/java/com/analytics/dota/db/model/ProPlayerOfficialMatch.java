package com.analytics.dota.db.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.annotations.UuidGenerator;

import java.time.LocalDateTime;
import java.time.LocalTime;

@Entity
@Table(name = "pro_player_official_match")
@Getter
@Setter
public class ProPlayerOfficialMatch {

    @Id
    @Column(name = "id")
    @UuidGenerator(style = UuidGenerator.Style.TIME)
    private String id;
    /**
     * Базовые параметры матча
     */
    @Column(name = "match_id")
    private Long matchId;
    @Column(name = "pro_team_official_match_id")
    private String proTeamOfficialMatchId;
    @Column(name = "account_id")
    private Long accountId;
    @Column(name = "pro_player_id")
    private String proPlayerId;
    @Column(name = "hero_Id")
    private String heroId;
    @Column(name = "match_date")
    private LocalDateTime matchDate;
    @Column(name = "duration")
    private LocalTime duration;
    @Column(name = "is_radiant_team")
    private Boolean radiantTeam;

    @Column(name = "is_randomed")
    private Boolean randomed;
    @Column(name = "is_repicked")
    private Boolean repicked;
    @Column(name = "is_win_predict")
    private Boolean winPredict;
    /**
     * Выйграл/проиграл
     */
    @Column(name = "is_win")
    private Boolean win;

    /**
     * Технические параметры
     */
    @Column(name = "patch")
    private Short patch;
    @Column(name = "game_mode")
    private Short gameMode;
    @Column(name = "lobby_type")
    private Short lobbyType;
    @Column(name = "party_size")
    private Short partySize;
    @Column(name = "region")
    private Short region;
    @Column(name = "rank_tier")
    private Short rankTier;
    @Column(name = "ping")
    private Short ping;
    @Column(name = "apm")
    private Short apm;

    /**
     * Метрики игры игрока
     */
    @Column(name = "level")
    private Short level;
    @Column(name = "taked_first_blood")
    private Boolean takedFirstBlood;
    @Column(name = "buyback_count")
    private Short buybackCount;

    @Column(name = "kills")
    private Short kills;
    @Column(name = "deaths")
    private Short deaths;
    @Column(name = "assists")
    private Short assists;
    @Column(name = "kda")
    private Double kda;

    @Column(name = "last_hits")
    private Short lastHits;
    @Column(name = "denies")
    private Short denies;

    @Column(name = "camps_stacked")
    private Short campsStacked;
    @Column(name = "creeps_stacked")
    private Short creepsStacked;

    @Column(name = "stun_duration")
    private Double stunDuration;

    @Column(name = "total_xp")
    private Integer totalXp;
    @Column(name = "xpm")
    private Short xpm;
    @Column(name = "net_worth")
    private Integer netWorth;
    @Column(name = "gpm")
    private Short gpm;
    @Column(name = "gold")
    private Integer gold;
    @Column(name = "gold_spent")
    private Integer goldSpent;

    /**
     * Нанесенный урон
     */
    @Column(name = "hero_damage")
    private Integer heroDamage;
    @Column(name = "hero_healing")
    private Integer heroHealing;
    @Column(name = "tower_damage")
    private Integer towerDamage;

    /**
     * Подобранные руны
     */
    @Column(name = "rune_pickups")
    private Short runePickups;
    /**
     * Покупка/установка вардов
     */
    @Column(name = "purchase_tpscroll")
    private Short purchaseTpscroll;
    @Column(name = "purchase_ward_observer")
    private Short purchaseWardObserver;
    @Column(name = "purchase_ward_sentry")
    private Short purchaseWardSentry;
    @Column(name = "obs_placed")
    private Short obsPlaced;
    @Column(name = "sen_placed")
    private Short senPlaced;

    /**
     * Убийства
     */
    @Column(name = "lane_kills")
    private Short laneKills;
    @Column(name = "neutral_kills")
    private Short neutralKills;
    @Column(name = "ancient_kills")
    private Short ancientKills;
    @Column(name = "necronomicon_kills")
    private Short necronomiconKills;
    @Column(name = "roshan_kills")
    private Short roshanKills;
    @Column(name = "courier_kills")
    private Short courierKills;
    @Column(name = "observer_kills")
    private Short observerKills;
    @Column(name = "sentry_kills")
    private Short sentryKills;
    @Column(name = "tower_kills")
    private Short towerKills;

    /**
     * Финальные итемы
     */
    @Column(name = "item_0")
    private Integer item0;
    @Column(name = "item_1")
    private Integer item1;
    @Column(name = "item_2")
    private Integer item2;
    @Column(name = "item_3")
    private Integer item3;
    @Column(name = "item_4")
    private Integer item4;
    @Column(name = "item_5")
    private Integer item5;
    @Column(name = "item_Neutral")
    private Integer itemNeutral;

    /**
     * TODO Пока не понятно как заполнять
     */
    @Column(name = "taked_first_tower")
    private Boolean takedFirstTower;
    @Column(name = "taked_first_roshan")
    private Boolean takedFirstRoshan;
    @Column(name = "snitched_aegis")
    private Boolean snitchedAegis;
    @Column(name = "barack_kills")
    private Short barackKills;

    @Column(name = "create_date")
    private LocalDateTime createDate;
    @Column(name = "modif_date")
    private LocalDateTime modifDate;
}
