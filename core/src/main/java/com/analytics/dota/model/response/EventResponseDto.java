package com.analytics.dota.model.response;

import jakarta.persistence.Column;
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
public class EventResponseDto {
    @NotBlank
    private String id;
    @NotBlank
    private String name;
    @NotNull
    private Integer eventId;
    private String tier;
    private String logoUrl;
    @NotNull
    private LocalDateTime createDate;
    @NotNull
    private LocalDateTime modifDate;
}
