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
@Table(name = "pro_team_official_pick_ban")
@Getter
@Setter
@ToString
public class ProTeamOfficialPickBan {
    @Id
    @Column(name = "id")
    @UuidGenerator(style = UuidGenerator.Style.TIME)
    private String id;
    @Column(name = "pro_team_official_match_id")
    private String proTeamOfficialMatchId;
    @Column(name = "pro_team_id")
    private String proTeamId;
    @Column(name = "is_pick")
    private Boolean isPick;
    @Column(name = "order")
    private Integer order;
    @Column(name = "hero_id")
    private String heroId;
    @Column(name = "create_date")
    private LocalDateTime createDate;
    @Column(name = "modif_date")
    private LocalDateTime modifDate;
}
