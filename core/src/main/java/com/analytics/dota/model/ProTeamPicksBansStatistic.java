package com.analytics.dota.model;

import com.analytics.dota.db.model.query.ProTeamPicksBansStatisticInfo;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class ProTeamPicksBansStatistic {
    private String proTeamId;
    private String proTeamName;
    private String proTeamTag;
    private String proTeamLogoUrl;
    private String proTeamImageId;
    private List<ProTeamPicksBansStatisticInfo> picksInfo;
    private List<ProTeamPicksBansStatisticInfo> bansInfo;
}
