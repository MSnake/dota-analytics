package com.analytics.dota.model.opendota;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
@NoArgsConstructor
public class ItemAttributeInfo {
    private String key;
    private String header;
    // Может приходить как строка, а может приходить в массива строка
    private Object value;
    private String footer;
}
