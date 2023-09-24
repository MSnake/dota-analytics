package com.analytics.dota.db.model.query;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class ProPlayerHeroStatInfo {
    private String proPlayerId;
    private String heroId;
    private Integer matchCount;
    private Integer winCount;
    private Integer loseCount;
    private Double winRate;
    private String heroName;
    private String imageUrl;
    private String iconUrl;
    private String imageId;
}
