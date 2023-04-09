package com.analytics.dota.model;

import java.util.HashMap;
import java.util.Map;

public enum ProcessingDataType {
    HERO("hero"),
    ITEM("item"),
    EVENT("event"),
    PRO_TEAM("proTeam"),
    PRO_TEAM_ROSTER("proTeamRoster"),
    PRO_PLAYER("proPlayer"),
    PRO_TEAM_OFFICIAL_MATCH("proTeamOfficialMatch"),
    PRO_PLAYER_OFFICIAL_MATCH("proPlayerOfficialMatch");

    private String name;

    // Reverse-lookup map for getting a day from an abbreviation
    private static final Map<String, ProcessingDataType> lookup = new HashMap<String, ProcessingDataType>();

    static {
        for (ProcessingDataType d : ProcessingDataType.values()) {
            lookup.put(d.getName(), d);
        }
    }

    private ProcessingDataType(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public static ProcessingDataType getByName(String name) {
        return lookup.get(name);
    }


}
