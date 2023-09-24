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
public class ProTeamPicksBansStatisticInfoResponseDto {
    @Schema(description = "Идентификатор героя")
    private String heroId;
    @Schema(description = "Название героя")
    private String heroName;
    @Schema(description = "URL изображения героя")
    private String heroImageUrl;
    @Schema(description = "URL иконки героя")
    private String heroIconUrl;
    @Schema(description = "Идентификатор файла с изображением героя")
    private String heroImageId;
    @Schema(description = "Количество выборов героя")
    private Integer count;
}
