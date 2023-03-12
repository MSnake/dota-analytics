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
public class ProPlayerOfficialMatchResponseDto {
    @NotBlank
    private String id;
    @NotNull
    private Integer matchId;
    @NotBlank
    private String proPlayerId;
    @NotBlank
    private String proTeamOfficialMatchId;
    @NotBlank
    private String heroId;
    private Boolean radiantTeam;
    @NotNull
    private LocalTime duration;
    @NotNull
    private LocalDateTime matchDate;

    private Boolean takedFirstBlood;
    private Boolean takedFirstTower;
    private Boolean takedFirstRoshan;
    private Boolean snitchedAegis;

    @NotNull
    private Short xpm;
    @NotNull
    private Short gpm;
    @NotNull
    private Short kill;
    @NotNull
    private Short death;
    @NotNull
    private Short assist;
    @NotNull
    private Byte destroyedTower;
    @NotNull
    private Byte destroyedBarack;
    @NotNull
    private Byte roshanKill;

    @NotNull
    private LocalDateTime createDate;
    @NotNull
    private LocalDateTime modifDate;
}
