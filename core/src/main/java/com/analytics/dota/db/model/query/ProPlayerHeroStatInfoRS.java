package com.analytics.dota.db.model.query;

public interface ProPlayerHeroStatInfoRS {
    String getProPlayerId();

    String getHeroId();

    Integer getMatchCount();

    Integer getWinCount();

    Integer getLoseCount();

    Double getWinRate();

    String getHeroName();

    String getImageUrl();

    String getIconUrl();

    String getImageId();
}
