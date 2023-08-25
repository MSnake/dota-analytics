package com.analytics.dota.model.response.versus;


import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
public class TeamSeriesResultResponseDto {
    @Schema(description = "Идентификатор команды в противостоянии")
    private String teamId;
    @Schema(description = "Количество победных матчей команды в противостоянии")
    private Integer score;
}
