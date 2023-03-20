package com.analytics.dota.model.request;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class TeamHeroPickRequestDto {
    private String firstPickHeroId;
    private String secondPickHeroId;
    private String thirdPickHeroId;
    private String fourthPickHeroId;
    private String fifthPickHeroId;
}
