package com.analytics.dota.model.response;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class ProTeamPlayerHeroesStatisticResponseDto {

    @Schema(description = "Идентификатор про команды")
    private String proTeamId;
    @Schema(description = "Идентификатор про игрока")
    private String proPlayerId;
    @Schema(description = "Статистика по героям игрока")
    private List<ProPlayerHeroStatInfoResponseDto> heroStatInfo;
}
