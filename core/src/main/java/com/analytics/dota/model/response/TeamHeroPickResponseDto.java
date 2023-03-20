package com.analytics.dota.model.response;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class TeamHeroPickResponseDto {
    @NotBlank
    private String id;
    private String firstPickHeroId;
    private String secondPickHeroId;
    private String thirdPickHeroId;
    private String fourthPickHeroId;
    private String fifthPickHeroId;
    @NotNull
    private LocalDateTime createDate;
    @NotNull
    private LocalDateTime modifDate;
}
