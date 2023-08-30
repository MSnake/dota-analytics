package com.analytics.dota.model.response;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;
import java.time.LocalTime;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class ProTeamOfficialMatchResponseDto {
    @NotBlank
    private String id;
    @NotNull
    private Long matchId;
    @NotBlank
    private String eventName;
    @NotBlank
    private String eventId;
    @NotBlank
    private String radiantTeamId;
    @NotBlank
    private String direTeamId;
    @NotNull
    private Short radiantScore;
    @NotNull
    private Short direScore;
    @NotNull
    private LocalTime duration;
    @NotNull
    private Boolean radiantWin;
    @NotNull
    private LocalDateTime matchDate;
    @NotNull
    private Byte lobbyType;
    @NotNull
    private LocalTime firstBloodTime;
    @NotNull
    private LocalDateTime createDate;
    @NotNull
    private LocalDateTime modifDate;
}
