package com.analytics.dota.model.opendota.matches;

import com.analytics.dota.model.opendota.LeagueInfo;
import com.analytics.dota.model.opendota.TeamInfo;
import com.fasterxml.jackson.annotation.JsonAlias;
import com.fasterxml.jackson.databind.PropertyNamingStrategies;
import com.fasterxml.jackson.databind.annotation.JsonNaming;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

import java.time.Instant;
import java.util.List;

@Getter
@Setter
@ToString
@NoArgsConstructor
@JsonNaming(PropertyNamingStrategies.SnakeCaseStrategy.class)
public class MatchInfo {
    private Long matchId;
    private Integer direTeamId;
    private Short direScore;
    private Integer radiantTeamId;
    private Short radiantScore;
    @JsonAlias({"leagueid"})
    private Integer leagueId;
    private LeagueInfo league;
    private Instant startTime;
    private Long duration;
    private Byte lobbyType;
    private Byte gameMode;
    private Boolean radiantWin;
    private Long firstBloodTime;
    private TeamInfo direTeam;
    private TeamInfo radiantTeam;
    private Integer seriesId;
    private Byte seriesType;
    private List<MatchPickBansInfo> picksBans;
    private List<MatchPlayerInfo> players;
    private List<MatchObjectiveInfo> objectives;

}
