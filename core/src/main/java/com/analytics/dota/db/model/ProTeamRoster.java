package com.analytics.dota.db.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.annotations.UuidGenerator;

import java.time.LocalDateTime;

@Entity
@Table(name = "pro_team_roster")
@Getter
@Setter
public class ProTeamRoster {
    @Id
    @Column(name = "id")
    @UuidGenerator(style = UuidGenerator.Style.TIME)
    private String id;
    @Column(name = "pro_team_id")
    private String proTeamId;
    @Column(name = "pro_player_id")
    private String proPlayerId;
    @Column(name = "start_date")
    private LocalDateTime startDate;
    @Column(name = "end_date")
    private LocalDateTime endDate;
    @Column(name = "is_active_member")
    private Boolean activeMember;
    @Column(name = "is_captain")
    private Boolean captain;
    @Column(name = "position_number")
    private Byte position;
    @Column(name = "create_date")
    private LocalDateTime createDate;
    @Column(name = "modif_date")
    private LocalDateTime modifDate;
}
