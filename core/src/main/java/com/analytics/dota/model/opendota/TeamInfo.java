package com.analytics.dota.model.opendota;

import com.fasterxml.jackson.databind.PropertyNamingStrategies;
import com.fasterxml.jackson.databind.annotation.JsonNaming;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

import java.time.Instant;

@Getter
@Setter
@ToString
@NoArgsConstructor
@JsonNaming(PropertyNamingStrategies.SnakeCaseStrategy.class)
public class TeamInfo {
    private Long teamId;
    private Double rating;
    private Integer wins;
    private Integer losses;
    private Instant lastMatchTime;
    private String radiantName;
    private Integer direTeamId;
    private String name;
    private String tag;
    private String logoUrl;
}
