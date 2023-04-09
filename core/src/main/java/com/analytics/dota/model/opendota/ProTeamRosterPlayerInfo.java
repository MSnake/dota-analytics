package com.analytics.dota.model.opendota;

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
public class ProTeamRosterPlayerInfo {
    private Long accountId;
    private String name;
    private Integer gamesPlayed;
    private Integer wins;
    private Boolean isCurrentTeamMember;
}
