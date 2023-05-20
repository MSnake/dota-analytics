package com.analytics.dota.model.opendota.matches;

import java.util.HashMap;
import java.util.Map;

public enum MatchObjectiveKeyEnum {
    DIRE_T1_TOP("npc_dota_badguys_tower1_top"),
    DIRE_T2_TOP("npc_dota_badguys_tower2_top"),
    DIRE_T3_TOP("npc_dota_badguys_tower3_top"),
    DIRE_T1_BOT("npc_dota_badguys_tower1_bot"),
    DIRE_T2_BOT("npc_dota_badguys_tower2_bot"),
    DIRE_T3_BOT("npc_dota_badguys_tower3_bot"),
    DIRE_T1_MID("npc_dota_badguys_tower1_mid"),
    DIRE_T2_MID("npc_dota_badguys_tower2_mid"),
    DIRE_T3_MID("npc_dota_badguys_tower3_mid"),
    DIRE_T4("npc_dota_badguys_tower4"),

    DIRE_MELEE_RAX_TOP("npc_dota_badguys_melee_rax_top"),
    DIRE_RANGE_RAX_TOP("npc_dota_badguys_range_rax_top"),
    DIRE_MELEE_RAX_BOT("npc_dota_badguys_melee_rax_bot"),
    DIRE_RANGE_RAX_BOT("npc_dota_badguys_range_rax_bot"),
    DIRE_MELEE_RAX_MID("npc_dota_badguys_melee_rax_mid"),
    DIRE_RANGE_RAX_MID("npc_dota_badguys_range_rax_mid"),

    DIRE_ANCIENT("npc_dota_badguys_fort"),

    RADIANT_T1_TOP("npc_dota_goodguys_tower1_top"),
    RADIANT_T2_TOP("npc_dota_goodguys_tower2_top"),
    RADIANT_T3_TOP("npc_dota_goodguys_tower3_top"),
    RADIANT_T1_BOT("npc_dota_goodguys_tower1_bot"),
    RADIANT_T2_BOT("npc_dota_goodguys_tower2_bot"),
    RADIANT_T3_BOT("npc_dota_goodguys_tower3_bot"),
    RADIANT_T1_MID("npc_dota_goodguys_tower1_mid"),
    RADIANT_T2_MID("npc_dota_goodguys_tower2_mid"),
    RADIANT_T3_MID("npc_dota_goodguys_tower3_mid"),
    RADIANT_T4("npc_dota_goodguys_tower4"),

    RADIANT_MELEE_RAX_TOP("npc_dota_goodguys_melee_rax_top"),
    RADIANT_RANGE_RAX_TOP("npc_dota_goodguys_range_rax_top"),
    RADIANT_MELEE_RAX_BOT("npc_dota_goodguys_melee_rax_bot"),
    RADIANT_RANGE_RAX_BOT("npc_dota_goodguys_range_rax_bot"),
    RADIANT_MELEE_RAX_MID("npc_dota_goodguys_melee_rax_mid"),
    RADIANT_RANGE_RAX_MID("npc_dota_goodguys_range_rax_mid"),

    RADIANT_ANCIENT("npc_dota_goodguys_fort");

    private final String keyMessage;

    // Reverse-lookup map
    private static final Map<String, MatchObjectiveKeyEnum> lookup = new HashMap<String, MatchObjectiveKeyEnum>();

    static {
        for (MatchObjectiveKeyEnum d : MatchObjectiveKeyEnum.values()) {
            lookup.put(d.getKeyMessage(), d);
        }
    }

    private MatchObjectiveKeyEnum(String keyMessage) {
        this.keyMessage = keyMessage;
    }

    public String getKeyMessage() {
        return keyMessage;
    }

    public static MatchObjectiveKeyEnum get(String keyMessage) {
        return lookup.get(keyMessage);
    }
}
