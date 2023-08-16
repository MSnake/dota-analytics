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
public class MatchCalendarResponseDto {
    @NotBlank
    private String id;
    @NotBlank
    private String firstTeamId;
    private Integer firstTeamScore;
    @NotBlank
    private String secondTeamId;
    private Integer secondTeamScore;
    @NotBlank
    private String matchFormatId;
    private String eventId;
    private String eventName;
    @NotNull
    private LocalDateTime eventDate;
    @NotNull
    private LocalDateTime createDate;
    @NotNull
    private LocalDateTime modifDate;
}
