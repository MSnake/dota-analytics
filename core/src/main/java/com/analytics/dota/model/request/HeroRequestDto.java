package com.analytics.dota.model.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class HeroRequestDto {
    @NotBlank
    private String name;
    @NotNull
    private Integer heroId;
    private String imageUrl;
    private String iconUrl;
    private String imageId;
}
