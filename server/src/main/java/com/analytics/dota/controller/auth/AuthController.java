package com.analytics.dota.controller.auth;

import com.analytics.dota.mapper.AuthApiKeyModelMapper;
import com.analytics.dota.service.auth.AuthApiKeyService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * Контроллер для работы с авторизацией
 */
@RestController
@RequiredArgsConstructor
@RequestMapping("/auth")
@Tag(name = "Auth", description = "API для работы с авторизацией")
public class AuthController {
    private final AuthApiKeyService service;
    private final AuthApiKeyModelMapper mapper;

    @PostMapping(value = "/sign/in", consumes = MediaType.APPLICATION_JSON_VALUE, produces = MediaType.APPLICATION_JSON_VALUE)
    @Operation(summary = "Верификация для авторизационных данных")
    public void signIn() {
    }
}
