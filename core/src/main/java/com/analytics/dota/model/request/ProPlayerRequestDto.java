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
public class ProPlayerRequestDto {
    @NotBlank
    private String name;
    @NotNull
    private Long accountId;
    @NotNull
    private Long steamId;
    private String steamUrl;
    private String photoUrl;
    private String imageId;
    private String countryCode;
}
