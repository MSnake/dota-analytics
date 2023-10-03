package com.analytics.dota.model.response.auth;

import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class AuthApiKeyIsAliveResponseDto {
    @NotNull
    private Boolean isAlive;
}
