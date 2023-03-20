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

@Entity
@Table(name = "team_hero_ban")
@Getter
@Setter
@ToString
public class TeamHeroBan {
    @Id
    @Column(name = "id")
    @UuidGenerator(style = UuidGenerator.Style.TIME)
    private String id;
    @Column(name = "first_ban_hero_id")
    private String firstBanHeroId;
    @Column(name = "second_ban_hero_id")
    private String secondBanHeroId;
    @Column(name = "third_ban_hero_id")
    private String thirdBanHeroId;
    @Column(name = "fourth_ban_hero_id")
    private String fourthBanHeroId;
    @Column(name = "fifth_ban_hero_id")
    private String fifthBanHeroId;
    @Column(name = "sixth_ban_hero_id")
    private String sixthBanHeroId;
    @Column(name = "seventh_ban_hero_id")
    private String seventhBanHeroId;
    @Column(name = "create_date")
    private LocalDateTime createDate;
    @Column(name = "modif_date")
    private LocalDateTime modifDate;
}
