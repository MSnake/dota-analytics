package com.analytics.dota.model.opendota;

import com.fasterxml.jackson.annotation.JsonAlias;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.PropertyNamingStrategies;
import com.fasterxml.jackson.databind.PropertyNamingStrategy;
import com.fasterxml.jackson.databind.annotation.JsonNaming;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

import java.util.List;

@Getter
@Setter
@ToString
@NoArgsConstructor
@JsonNaming(PropertyNamingStrategies.SnakeCaseStrategy.class)
public class HeroInfo {

    private Integer id;
    private String name;
    private String localizedName;
    private String primaryAttr;
    private String attackType;
    private List<String> roles;
    private String img;
    private String icon;
    private Integer baseHealth;
    private Double baseHealthRegen;
    private Integer baseMana;
    private Double baseManaRegen;
    private Integer baseArmor;
    private Integer baseMr;
    private Integer baseAttackMin;
    private Integer baseAttackMax;
    private Integer baseStr;
    private Integer baseAgi;
    private Integer baseInt;
    private Double strGain;
    private Double agiGain;
    private Double intGain;
    private Integer attackRange;
    private Integer projectileSpeed;
    private Double attackRate;
    private Integer baseAttackTime;
    private Double attackPoint;
    private Integer moveSpeed;
    private Double turnRate;
    private Boolean cmEnabled;
    private Integer legs;
    private Integer dayVision;
    private Integer nightVision;

}
