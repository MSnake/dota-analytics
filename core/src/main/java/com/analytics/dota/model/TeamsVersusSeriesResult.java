package com.analytics.dota.model;


import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;

@Getter
@Setter
@NoArgsConstructor
public class TeamsVersusSeriesResult {
    private String eventId;
    private LocalDate matchDate;
    private TeamSeriesResult firstTeamResult;
    private TeamSeriesResult secondTeamResult;
}
