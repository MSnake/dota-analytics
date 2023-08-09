package com.analytics.dota.model.request;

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
public class MatchCalendarRequestDto {
    @NotBlank
    private String firstTeamId;
    @NotBlank
    private String secondTeamId;
    @NotBlank
    private String matchFormatId;
    private String eventId;
    private String eventName;
    @NotNull
    private LocalDateTime eventDate;
}
