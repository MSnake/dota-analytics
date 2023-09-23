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
public class ProTeamResponseDto {
    @NotBlank
    private String id;
    @NotBlank
    private String name;
    private String tag;
    @NotNull
    private Integer teamId;
    private Double rating;
    private Integer wins;
    private Integer losses;
    private String logoUrl;
    private String imageId;
    @NotNull
    private LocalDateTime createDate;
    @NotNull
    private LocalDateTime modifDate;
}
