package com.analytics.dota.model.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

@Getter
@Setter
@ToString
@NoArgsConstructor
@AllArgsConstructor
public class ProTeamOfficialPickBanRequestDto {
    @NotBlank
    private String proTeamOfficialMatchId;
    @NotBlank
    private String proTeamId;
    @NotNull
    private Boolean isPick;
    @NotNull
    private Integer order;
    @NotBlank
    private String heroId;
}
