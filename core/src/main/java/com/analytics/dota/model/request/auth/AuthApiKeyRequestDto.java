package com.analytics.dota.model.request.auth;

import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class AuthApiKeyRequestDto {
    private String name;
    private String description;
    private String email;
    @NotNull
    private LocalDate expireDate;
}
