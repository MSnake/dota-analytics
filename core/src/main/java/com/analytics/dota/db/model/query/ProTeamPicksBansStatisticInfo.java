package com.analytics.dota.db.model.query;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class ProTeamPicksBansStatisticInfo {
    private String proTeamId;
    private String proTeamName;
    private String proTeamTag;
    private String proTeamLogoUrl;
    private String proTeamImageId;
    private String heroId;
    private String heroName;
    private String heroImageUrl;
    private String heroIconUrl;
    private String heroImageId;
    private Boolean isPick;
    private Integer count;
}
