package com.analytics.dota.model;

import com.analytics.dota.db.model.query.ProPlayerHeroStatInfo;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class ProTeamPlayerHeroesStatistic {

    private String proTeamId;
    private String proPlayerId;
    private List<ProPlayerHeroStatInfo> heroStatInfo;
}
