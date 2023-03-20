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
@Table(name = "team_hero_pick")
@Getter
@Setter
@ToString
public class TeamHeroPick {
    @Id
    @Column(name = "id")
    @UuidGenerator(style = UuidGenerator.Style.TIME)
    private String id;
    @Column(name = "first_pick_hero_id")
    private String firstPickHeroId;
    @Column(name = "second_pick_hero_id")
    private String secondPickHeroId;
    @Column(name = "third_pick_hero_id")
    private String thirdPickHeroId;
    @Column(name = "fourth_pick_hero_id")
    private String fourthPickHeroId;
    @Column(name = "fifth_pick_hero_id")
    private String fifthPickHeroId;
    @Column(name = "create_date")
    private LocalDateTime createDate;
    @Column(name = "modif_date")
    private LocalDateTime modifDate;
}
