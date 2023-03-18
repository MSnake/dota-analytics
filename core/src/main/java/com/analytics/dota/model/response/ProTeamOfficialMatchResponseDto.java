package com.analytics.dota.model.response;

import jakarta.persistence.Column;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.Instant;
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

    // Radiant Bans
    @NotBlank
    private String radiantFirstBanHeroId;
    @NotBlank
    private String radiantSecondBanHeroId;
    @NotBlank
    private String radiantThirdBanHeroId;
    @NotBlank
    private String radiantFourthBanHeroId;
    @NotBlank
    private String radiantFifthBanHeroId;
    @NotBlank
    private String radiantSixthBanHeroId;
    @NotBlank
    private String radiantSeventhBanHeroId;
    // Dire Bans
    @NotBlank
    private String direFirstBanHeroId;
    @NotBlank
    private String direSecondBanHeroId;
    @NotBlank
    private String direThirdBanHeroId;
    @NotBlank
    private String direFourthBanHeroId;
    @NotBlank
    private String direFifthBanHeroId;
    @NotBlank
    private String direSixthBanHeroId;
    @NotBlank
    private String direSeventhBanHeroId;
    // Radiant Picks
    @NotBlank
    private String radiantFirstPickHeroId;
    @NotBlank
    private String radiantSecondPickHeroId;
    @NotBlank
    private String radiantThirdPickHeroId;
    @NotBlank
    private String radiantFourthPickHeroId;
    @NotBlank
    private String radiantFifthPickHeroId;
    // Dire Picks
    @NotBlank
    private String direFirstPickHeroId;
    @NotBlank
    private String direSecondPickHeroId;
    @NotBlank
    private String direThirdPickHeroId;
    @NotBlank
    private String direFourthPickHeroId;
    @NotBlank
    private String direFifthPickHeroId;

    @NotNull
    private LocalDateTime createDate;
    @NotNull
    private LocalDateTime modifDate;
}
