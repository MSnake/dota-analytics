package com.analytics.dota.db.model.query;

public interface ProTeamPicksBansStatisticInfoRS {
    String getProTeamId();

    String getProTeamName();

    String getProTeamTag();

    String getProTeamLogoUrl();

    String getProTeamImageId();

    String getHeroId();

    String getHeroName();

    String getHeroImageUrl();

    String getHeroIconUrl();

    String getHeroImageId();

    Boolean getIsPick();

    Integer getCount();
}
