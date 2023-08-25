package com.analytics.dota.model.response;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

import java.time.LocalDateTime;

@Getter
@Setter
@ToString
@NoArgsConstructor
@AllArgsConstructor
public class ProTeamOfficialPickBanResponseDto {
    @NotBlank
    private String id;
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
    @NotNull
    private LocalDateTime createDate;
    @NotNull
    private LocalDateTime modifDate;
}
