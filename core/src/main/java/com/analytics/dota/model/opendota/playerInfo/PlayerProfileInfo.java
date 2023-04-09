package com.analytics.dota.model.opendota.playerInfo;

import com.fasterxml.jackson.annotation.JsonAlias;
import com.fasterxml.jackson.databind.PropertyNamingStrategies;
import com.fasterxml.jackson.databind.annotation.JsonNaming;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

import java.time.Instant;

@Getter
@Setter
@ToString
@NoArgsConstructor
@JsonNaming(PropertyNamingStrategies.SnakeCaseStrategy.class)
public class PlayerProfileInfo {
    private Long accountId;
    private String name;
    @JsonAlias({"personaname"})
    private String personaName;
    private Boolean plus;
    private Integer cheese;
    @JsonAlias({"steamid"})
    private Long steamId;
    private String avatar;
    @JsonAlias({"avatarmedium"})
    private String avatarMedium;
    @JsonAlias({"avatarfull"})
    private String avatarFull;
    @JsonAlias({"profileurl"})
    private String profileurl;
    private Instant lastLogin;
    @JsonAlias({"loccountrycode"})
    private String locCountryCode;
    private String status;
    private Boolean isContributor;
    private Boolean isSubscriber;
}
