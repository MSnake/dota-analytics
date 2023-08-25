package com.analytics.dota.model.response.versus;


import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;

@Getter
@Setter
@NoArgsConstructor
public class TeamsVersusSeriesResultResponseDto {
    @Schema(description = "Идентификатор турнира")
    private String eventId;
    @Schema(description = "Дата матча")
    private LocalDate matchDate;
    @Schema(description = "Результат первой команды в противостоянии")
    private TeamSeriesResultResponseDto firstTeamResult;
    @Schema(description = "Результат второй команды в противостоянии")
    private TeamSeriesResultResponseDto secondTeamResult;
}
