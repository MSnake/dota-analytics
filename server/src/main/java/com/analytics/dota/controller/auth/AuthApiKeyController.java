package com.analytics.dota.controller.auth;

import com.analytics.dota.db.model.auth.AuthApiKey;
import com.analytics.dota.mapper.AuthApiKeyModelMapper;
import com.analytics.dota.model.request.auth.AuthApiKeyRequestDto;
import com.analytics.dota.model.response.auth.AuthApiKeyIsAliveResponseDto;
import com.analytics.dota.model.response.auth.AuthApiKeyResponseDto;
import com.analytics.dota.service.auth.AuthApiKeyService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

import static java.util.stream.Collectors.toList;

/**
 * Контроллер для работы с сущностью "AuthApiKey"
 */
@RestController
@RequiredArgsConstructor
@RequestMapping("/auth/api-key")
@Tag(name = "AuthApiKey", description = "API для работы с ключами доступа")
public class AuthApiKeyController {
    private final AuthApiKeyService service;
    private final AuthApiKeyModelMapper mapper;

    @PostMapping(value = "/create", consumes = MediaType.APPLICATION_JSON_VALUE, produces = MediaType.APPLICATION_JSON_VALUE)
    @Operation(summary = "Создание информации о новом ключе доступа")
    public AuthApiKeyResponseDto create(@Parameter(description = "информация о новом ключе доступа", required = true) @RequestBody AuthApiKeyRequestDto data) {
        AuthApiKey createData = mapper.authApiKeyRequestDtoToAuthApiKey(data);
        return mapper.authApiKeyToAuthApiKeyResponseDto(service.create(createData));
    }

    @PostMapping(value = "/{id}/update", consumes = MediaType.APPLICATION_JSON_VALUE, produces = MediaType.APPLICATION_JSON_VALUE)
    @Operation(summary = "Обновление информации о ключе доступа")
    public AuthApiKeyResponseDto update(@Parameter(description = "идентификатор ключа доступа", example = "5faff021-0f03-4667-9aea-e6d643705437", required = true) @PathVariable String id,
                                        @Parameter(description = "обновленная информация о ключе доступа", required = true) @RequestBody AuthApiKeyRequestDto data) {
        AuthApiKey toUpdate = mapper.authApiKeyRequestDtoToAuthApiKey(data);
        toUpdate.setId(id);
        return mapper.authApiKeyToAuthApiKeyResponseDto(service.update(toUpdate));
    }

    @GetMapping(value = "/{id}", produces = MediaType.APPLICATION_JSON_VALUE)
    @Operation(summary = "Получение информации о ключе доступа")
    public AuthApiKeyResponseDto getById(@Parameter(description = "идентификатор ключа доступа", example = "5faff021-0f03-4667-9aea-e6d643705437", required = true) @PathVariable String id) {
        return mapper.authApiKeyToAuthApiKeyResponseDto(service.getById(id));
    }

    @GetMapping(produces = MediaType.APPLICATION_JSON_VALUE)
    @Operation(summary = "Получение информации обо всех ключах доступа")
    public List<AuthApiKeyResponseDto> findAll() {
        return service.findAll().stream().map(mapper::authApiKeyToAuthApiKeyResponseDto).collect(toList());
    }

    @GetMapping(value = "/{id}/isAlive", produces = MediaType.APPLICATION_JSON_VALUE)
    @Operation(summary = "Получение информации является ли ключ доступа активным")
    public AuthApiKeyIsAliveResponseDto isAlive(@Parameter(description = "идентификатор ключа доступа", example = "5faff021-0f03-4667-9aea-e6d643705437", required = true) @PathVariable String id) {
        return new AuthApiKeyIsAliveResponseDto(service.isAliveApiKey(id));
    }

    @DeleteMapping(value = "/{id}", produces = MediaType.APPLICATION_JSON_VALUE)
    @Operation(summary = "Удаление информации о ключе доступа")
    public void removeById(@Parameter(description = "идентификатор ключа доступа", example = "5faff021-0f03-4667-9aea-e6d643705437", required = true) @PathVariable String id) {
        service.remove(id);
    }
}
