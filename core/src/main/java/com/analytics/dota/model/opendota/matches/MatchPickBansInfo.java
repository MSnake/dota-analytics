package com.analytics.dota.model.opendota.matches;

import com.fasterxml.jackson.databind.PropertyNamingStrategies;
import com.fasterxml.jackson.databind.annotation.JsonNaming;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

@Getter
@Setter
@ToString
@NoArgsConstructor
@JsonNaming(PropertyNamingStrategies.SnakeCaseStrategy.class)
public class MatchPickBansInfo {
    private Long matchId;
    private Boolean isPick;
    private Integer heroId;
    private Integer team;
    private Integer order;
    private Integer ord;
}
