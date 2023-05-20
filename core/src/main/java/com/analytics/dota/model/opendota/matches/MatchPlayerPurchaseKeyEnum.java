package com.analytics.dota.model.opendota.matches;

import java.util.HashMap;
import java.util.Map;

public enum MatchPlayerPurchaseKeyEnum {
    TP("tpscroll"),
    OBSERVER_WARD("ward_observer"),
    SENTRY_WARD("ward_sentry");
    private final String purchaseItemName;

    // Reverse-lookup map
    private static final Map<String, MatchPlayerPurchaseKeyEnum> lookup = new HashMap<String, MatchPlayerPurchaseKeyEnum>();

    static {
        for (MatchPlayerPurchaseKeyEnum d : MatchPlayerPurchaseKeyEnum.values()) {
            lookup.put(d.getPurchaseItemName(), d);
        }
    }

    private MatchPlayerPurchaseKeyEnum(String purchaseItemName) {
        this.purchaseItemName = purchaseItemName;
    }

    public String getPurchaseItemName() {
        return purchaseItemName;
    }

    public static MatchPlayerPurchaseKeyEnum get(String purchaseItemName) {
        return lookup.get(purchaseItemName);
    }
}
