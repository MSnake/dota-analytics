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
public class MatchObjectiveInfo {

    private Integer time;
    private String type;
    private String unit;
    private Object key;
    private Integer value;
    private Integer killer;
    private Integer team;
    private Integer slot;
    private Integer playerSlot;
}
