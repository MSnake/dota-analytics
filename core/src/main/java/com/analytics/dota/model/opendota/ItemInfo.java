package com.analytics.dota.model.opendota;


import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

import java.util.List;

@Getter
@Setter
@ToString
@NoArgsConstructor
public class ItemInfo {
    private List<String> hint;
    private Integer id;
    private String img;
    private String dname;
    private String qual;
    private Integer cost;
    private String notes;
    private List<ItemAttributeInfo> attrib;
    private Boolean mc;
    // Может приходить как число, а может приходить в виде булевого значения
    private Object cd;
    private String lore;
    private List<String> components;
    private Boolean created;
    private Boolean charges;

}
