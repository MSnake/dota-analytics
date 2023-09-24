package com.analytics.dota.model.response;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class ProPlayerHeroStatInfoResponseDto {
    @Schema(description = "Идентификатор про игрока")
    private String proPlayerId;
    @Schema(description = "Идентификатор героя")
    private String heroId;
    @Schema(description = "Количество матчей, сыгранных за этого героя")
    private Integer matchCount;
    @Schema(description = "Количество выйгранных матчей за этого героя")
    private Integer winCount;
    @Schema(description = "Количество проигранных матчей за этого героя")
    private Integer loseCount;
    @Schema(description = "Процент побед за этого героя")
    private Double winRate;
    @Schema(description = "Имя героя")
    private String heroName;
    @Schema(description = "Изображение героя")
    private String imageUrl;
    @Schema(description = "Иконка героя")
    private String iconUrl;
    @Schema(description = "Идентификатор файла с изображением героя")
    private String imageId;
}
