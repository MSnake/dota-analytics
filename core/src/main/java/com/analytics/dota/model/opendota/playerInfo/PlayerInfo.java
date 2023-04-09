package com.analytics.dota.model.opendota.playerInfo;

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
public class PlayerInfo {
    private PlayerProfileInfo profile;
    private Integer soloCompetitiveRank;
    private Integer rankTier;
    private Integer competitiveRank;
    private MmrInfo mmrEstimate;
}
