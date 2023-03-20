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
public class TeamHeroBanResponseDto {
    @NotBlank
    private String id;
    private String firstBanHeroId;
    private String secondBanHeroId;
    private String thirdBanHeroId;
    private String fourthBanHeroId;
    private String fifthBanHeroId;
    private String sixthBanHeroId;
    private String seventhBanHeroId;
    @NotNull
    private LocalDateTime createDate;
    @NotNull
    private LocalDateTime modifDate;
}
