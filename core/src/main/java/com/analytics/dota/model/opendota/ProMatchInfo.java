package com.analytics.dota.model.opendota;

import com.fasterxml.jackson.annotation.JsonAlias;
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
public class ProMatchInfo {
    private Long matchId;
    private Integer duration;
    private Instant startTime;
    private Integer radiantTeamId;
    private String radiantName;
    private Integer direTeamId;
    private String direName;
    @JsonAlias({"leagueid"})
    private Integer leagueId;
    private String leagueName;
    private Integer seriesId;
    private Integer seriesType;
    private Integer radiantScore;
    private Integer direScore;
    private Boolean radiantWin;
}
