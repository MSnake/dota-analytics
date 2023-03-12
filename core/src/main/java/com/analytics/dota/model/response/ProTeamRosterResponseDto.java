package com.analytics.dota.model.response;

import jakarta.persistence.Column;
import jakarta.persistence.Id;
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
public class ProTeamRosterResponseDto {
    @NotBlank
    private String id;
    @NotBlank
    private String proTeamId;
    @NotBlank
    private String proPlayerId;
    @NotNull
    private LocalDateTime startDate;
    private LocalDateTime endDate;
    private Boolean activeMember;
    private Boolean captain;
    @NotNull
    private Byte position;
    @NotNull
    private LocalDateTime createDate;
    @NotNull
    private LocalDateTime modifDate;
}
