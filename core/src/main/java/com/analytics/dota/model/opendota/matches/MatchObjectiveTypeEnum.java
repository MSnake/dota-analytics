package com.analytics.dota.model.opendota.matches;

import java.util.HashMap;
import java.util.Map;

public enum MatchObjectiveTypeEnum {
    FIRSTBLOOD("CHAT_MESSAGE_FIRSTBLOOD"),
    COURIER_LOST("CHAT_MESSAGE_COURIER_LOST"),
    ROSHAN_KILL("CHAT_MESSAGE_ROSHAN_KILL"),
    GET_AEGIS("CHAT_MESSAGE_AEGIS"),
    BUILDING_KILL("building_kill");

    private final String chatMessage;

    // Reverse-lookup map
    private static final Map<String, MatchObjectiveTypeEnum> lookup = new HashMap<String, MatchObjectiveTypeEnum>();

    static {
        for (MatchObjectiveTypeEnum d : MatchObjectiveTypeEnum.values()) {
            lookup.put(d.getChatMessage(), d);
        }
    }

    private MatchObjectiveTypeEnum(String chatMessage) {
        this.chatMessage = chatMessage;
    }

    public String getChatMessage() {
        return chatMessage;
    }

    public static MatchObjectiveTypeEnum get(String chatMessage) {
        return lookup.get(chatMessage);
    }
}
