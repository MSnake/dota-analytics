package com.analytics.dota.model.request;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class TeamHeroBanRequestDto {
    private String firstBanHeroId;
    private String secondBanHeroId;
    private String thirdBanHeroId;
    private String fourthBanHeroId;
    private String fifthBanHeroId;
    private String sixthBanHeroId;
    private String seventhBanHeroId;
}
