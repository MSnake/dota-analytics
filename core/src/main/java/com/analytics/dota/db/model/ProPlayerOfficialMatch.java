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
    @Column(name = "match_id")
    private Integer matchId;
    @Column(name = "pro_player_id")
    private String proPlayerId;
    @Column(name = "pro_team_official_match_id")
    private String proTeamOfficialMatchId;
    @Column(name = "hero_Id")
    private String heroId;
    @Column(name = "is_radiant_team")
    private Boolean radiantTeam;
    @Column(name = "duration")
    private LocalTime duration;
    @Column(name = "match_date")
    private LocalDateTime matchDate;

    @Column(name = "taked_first_blood")
    private Boolean takedFirstBlood;
    @Column(name = "taked_first_tower")
    private Boolean takedFirstTower;
    @Column(name = "taked_first_roshan")
    private Boolean takedFirstRoshan;
    @Column(name = "snitched_aegis")
    private Boolean snitchedAegis;

    @Column(name = "xpm")
    private Short xpm;
    @Column(name = "gpm")
    private Short gpm;
    @Column(name = "kill")
    private Short kill;
    @Column(name = "death")
    private Short death;
    @Column(name = "assist")
    private Short assist;
    @Column(name = "destroyed_tower")
    private Byte destroyedTower;
    @Column(name = "destroyed_barack")
    private Byte destroyedBarack;
    @Column(name = "roshan_kill")
    private Byte roshanKill;

    @Column(name = "create_date")
    private LocalDateTime createDate;
    @Column(name = "modif_date")
    private LocalDateTime modifDate;
}
