package com.analytics.dota.db.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;
import org.hibernate.annotations.UuidGenerator;

import java.time.LocalDateTime;
import java.time.LocalTime;

@Entity
@Table(name = "pro_team_official_match")
@Getter
@Setter
@ToString
public class ProTeamOfficialMatch {
    @Id
    @Column(name = "id")
    @UuidGenerator(style = UuidGenerator.Style.TIME)
    private String id;
    @Column(name = "match_id")
    private Long matchId;
    @Column(name = "event_name")
    private String eventName;
    @Column(name = "event_id")
    private String eventId;
    @Column(name = "radiant_team_id")
    private String radiantTeamId;
    @Column(name = "dire_team_id")
    private String direTeamId;
    @Column(name = "radiant_score")
    private Short radiantScore;
    @Column(name = "dire_score")
    private Short direScore;
    @Column(name = "duration")
    private LocalTime duration;
    @Column(name = "is_radiant_win")
    private Boolean radiantWin;
    @Column(name = "match_date")
    private LocalDateTime matchDate;
    @Column(name = "lobby_type")
    private Byte lobbyType;
    @Column(name = "first_blood_time")
    private LocalTime firstBloodTime;
    // Radiant Pick/Bans
    @Column(name = "radiant_picks_id")
    private String radiantPicksId;
    @Column(name = "radiant_bans_id")
    private String radiantBansId;
    // Dire Pick/Bans
    @Column(name = "dire_picks_id")
    private String direPicksId;
    @Column(name = "dire_bans_id")
    private String direBansId;
    @Column(name = "create_date")
    private LocalDateTime createDate;
    @Column(name = "modif_date")
    private LocalDateTime modifDate;
}
