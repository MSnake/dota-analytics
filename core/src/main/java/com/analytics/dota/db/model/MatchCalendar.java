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
@Table(name = "match_calendar")
@Getter
@Setter
public class MatchCalendar {
    @Id
    @Column(name = "id")
    @UuidGenerator(style = UuidGenerator.Style.TIME)
    private String id;
    @Column(name = "first_team_id")
    private String firstTeamId;
    @Column(name = "first_team_score")
    private Integer firstTeamScore;
    @Column(name = "second_team_id")
    private String secondTeamId;
    @Column(name = "second_team_score")
    private Integer secondTeamScore;
    @Column(name = "match_format_id")
    private String matchFormatId;
    @Column(name = "event_id")
    private String eventId;
    @Column(name = "event_name")
    private String eventName;
    @Column(name = "event_date")
    private LocalDateTime eventDate;
    @Column(name = "create_date")
    private LocalDateTime createDate;
    @Column(name = "modif_date")
    private LocalDateTime modifDate;
}
