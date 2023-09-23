package com.analytics.dota.model.response;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class ProPlayerResponseDto {
    @NotBlank
    private String id;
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
    @NotNull
    private LocalDateTime createDate;
    @NotNull
    private LocalDateTime modifDate;
}
