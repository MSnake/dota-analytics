package com.analytics.dota.db.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;
import org.hibernate.annotations.UuidGenerator;

import java.time.Instant;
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

    // Radiant Bans
    @Column(name = "radiant_first_ban_hero_id")
    private String radiantFirstBanHeroId;
    @Column(name = "radiant_second_ban_hero_id")
    private String radiantSecondBanHeroId;
    @Column(name = "radiant_third_ban_hero_id")
    private String radiantThirdBanHeroId;
    @Column(name = "radiant_fourth_ban_hero_id")
    private String radiantFourthBanHeroId;
    @Column(name = "radiant_fifth_ban_hero_id")
    private String radiantFifthBanHeroId;
    @Column(name = "radiant_sixth_ban_hero_id")
    private String radiantSixthBanHeroId;
    @Column(name = "radiant_seventh_ban_hero_id")
    private String radiantSeventhBanHeroId;
    // Dire Bans
    @Column(name = "dire_first_ban_hero_id")
    private String direFirstBanHeroId;
    @Column(name = "dire_second_ban_hero_id")
    private String direSecondBanHeroId;
    @Column(name = "dire_third_ban_hero_id")
    private String direThirdBanHeroId;
    @Column(name = "dire_fourth_ban_hero_id")
    private String direFourthBanHeroId;
    @Column(name = "dire_fifth_ban_hero_id")
    private String direFifthBanHeroId;
    @Column(name = "dire_sixth_ban_hero_id")
    private String direSixthBanHeroId;
    @Column(name = "dire_seventh_ban_hero_id")
    private String direSeventhBanHeroId;
    // Radiant Picks
    @Column(name = "radiant_first_pick_hero_id")
    private String radiantFirstPickHeroId;
    @Column(name = "radiant_second_pick_hero_id")
    private String radiantSecondPickHeroId;
    @Column(name = "radiant_third_pick_hero_id")
    private String radiantThirdPickHeroId;
    @Column(name = "radiant_fourth_pick_hero_id")
    private String radiantFourthPickHeroId;
    @Column(name = "radiant_fifth_pick_hero_id")
    private String radiantFifthPickHeroId;
    // Dire Picks
    @Column(name = "dire_first_pick_hero_id")
    private String direFirstPickHeroId;
    @Column(name = "dire_second_pick_hero_id")
    private String direSecondPickHeroId;
    @Column(name = "dire_third_pick_hero_id")
    private String direThirdPickHeroId;
    @Column(name = "dire_fourth_pick_hero_id")
    private String direFourthPickHeroId;
    @Column(name = "dire_fifth_pick_hero_id")
    private String direFifthPickHeroId;

    @Column(name = "create_date")
    private LocalDateTime createDate;
    @Column(name = "modif_date")
    private LocalDateTime modifDate;
}
