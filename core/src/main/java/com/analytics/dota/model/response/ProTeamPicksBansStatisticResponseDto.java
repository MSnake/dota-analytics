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
public class ProTeamPicksBansStatisticResponseDto {
    @Schema(description = "Идентификатор про команды")
    private String proTeamId;
    @Schema(description = "Название про команды")
    private String proTeamName;
    @Schema(description = "Тег про команды")
    private String proTeamTag;
    @Schema(description = "URL логотипа про команды")
    private String proTeamLogoUrl;
    @Schema(description = "Идентификатор файла с изображением логотипа про команды")
    private String proTeamImageId;
    @Schema(description = "Статистика по пикам")
    private List<ProTeamPicksBansStatisticInfoResponseDto> picksInfo;
    @Schema(description = "Статистика по банам")
    private List<ProTeamPicksBansStatisticInfoResponseDto> bansInfo;
}
