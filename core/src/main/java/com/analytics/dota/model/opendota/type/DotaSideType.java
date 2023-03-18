package com.analytics.dota.model.opendota.type;

import java.util.HashMap;
import java.util.Map;

public enum DotaSideType {
    RADIANT(0),
    DIRE(1);

    private Integer sideNumber;

    // Reverse-lookup map for getting a day from an abbreviation
    private static final Map<Integer, DotaSideType> lookup = new HashMap<Integer, DotaSideType>();

    static {
        for (DotaSideType d : DotaSideType.values()) {
            lookup.put(d.getSideNumber(), d);
        }
    }

    private DotaSideType(Integer sideNumber) {
        this.sideNumber = sideNumber;
    }

    public Integer getSideNumber() {
        return sideNumber;
    }

    public static DotaSideType get(Short sideNumber) {
        return lookup.get(sideNumber);
    }


}
