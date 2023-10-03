package com.analytics.dota.controller.auth;

import com.analytics.dota.db.model.auth.User;
import com.analytics.dota.db.model.auth.UserRoleType;
import com.analytics.dota.mapper.UserModelMapper;
import com.analytics.dota.model.request.auth.UserChangePasswordRequestDto;
import com.analytics.dota.model.request.auth.UserRequestDto;
import com.analytics.dota.model.request.auth.UserUpdateRequestDto;
import com.analytics.dota.model.response.auth.UserResponseDto;
import com.analytics.dota.service.auth.UserService;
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

import java.util.Arrays;
import java.util.List;

import static java.util.stream.Collectors.toList;

/**
 * Контроллер для работы с сущностью "User"
 */
@RestController
@RequiredArgsConstructor
@RequestMapping("/user")
@Tag(name = "User", description = "API для работы с пользователями")
public class UserController {
    private final UserService service;
    private final UserModelMapper mapper;

    @PostMapping(value = "/create", consumes = MediaType.APPLICATION_JSON_VALUE, produces = MediaType.APPLICATION_JSON_VALUE)
    @Operation(summary = "Создание информации о новом пользователе")
    public UserResponseDto create(@Parameter(description = "информация о новом пользователе", required = true) @RequestBody UserRequestDto data) {
        User createData = mapper.userRequestDtoToUser(data);
        return mapper.userToUserResponseDto(service.create(createData));
    }

    @PostMapping(value = "/{id}/update", consumes = MediaType.APPLICATION_JSON_VALUE, produces = MediaType.APPLICATION_JSON_VALUE)
    @Operation(summary = "Обновление информации о пользователе")
    public UserResponseDto update(@Parameter(description = "идентификатор пользователя", example = "5faff021-0f03-4667-9aea-e6d643705437", required = true) @PathVariable String id,
                                  @Parameter(description = "обновленная информация о пользователе", required = true) @RequestBody UserUpdateRequestDto data) {
        User toUpdate = mapper.userUpdateRequestDtoToUser(data);
        toUpdate.setId(id);
        return mapper.userToUserResponseDto(service.update(toUpdate));
    }

    @PostMapping(value = "/{id}/changePassword", consumes = MediaType.APPLICATION_JSON_VALUE, produces = MediaType.APPLICATION_JSON_VALUE)
    @Operation(summary = "Обновление пароля пользователя")
    public UserResponseDto changePassword(@Parameter(description = "идентификатор пользователя", example = "5faff021-0f03-4667-9aea-e6d643705437", required = true) @PathVariable String id,
                                          @Parameter(description = "информация для смены пароля", required = true) @RequestBody UserChangePasswordRequestDto data) {
        return mapper.userToUserResponseDto(service.changePassword(id, data.getOldPassword(), data.getNewPassword()));
    }

    @GetMapping(value = "/{id}", produces = MediaType.APPLICATION_JSON_VALUE)
    @Operation(summary = "Получение информации о пользователе по идентификатору")
    public UserResponseDto getById(@Parameter(description = "идентификатор пользователя", example = "5faff021-0f03-4667-9aea-e6d643705437", required = true) @PathVariable String id) {
        return mapper.userToUserResponseDto(service.getById(id));
    }

    @GetMapping(value = "/username/{username}", produces = MediaType.APPLICATION_JSON_VALUE)
    @Operation(summary = "Получение информации о пользователе по имени")
    public UserResponseDto getByUsername(@Parameter(description = "имя пользователя", example = "ivanov", required = true) @PathVariable String username) {
        return mapper.userToUserResponseDto(service.getByUsername(username));
    }

    @GetMapping(value = "/email/{email}", produces = MediaType.APPLICATION_JSON_VALUE)
    @Operation(summary = "Получение информации о пользователе по электронной почте")
    public UserResponseDto getByEmail(@Parameter(description = "имя пользователя", example = "ivanov@mail.ru", required = true) @PathVariable String email) {
        return mapper.userToUserResponseDto(service.getByEmail(email));
    }

    @GetMapping(produces = MediaType.APPLICATION_JSON_VALUE)
    @Operation(summary = "Получение информации обо всех пользователях")
    public List<UserResponseDto> findAll() {
        return service.findAll().stream().map(mapper::userToUserResponseDto).collect(toList());
    }

    @GetMapping(value = "/role", produces = MediaType.APPLICATION_JSON_VALUE)
    @Operation(summary = "Получение информации обо всех ролях пользователя")
    public List<UserRoleType> findAllRoles() {
        return Arrays.stream(UserRoleType.values()).toList();
    }

    @DeleteMapping(value = "/{id}", produces = MediaType.APPLICATION_JSON_VALUE)
    @Operation(summary = "Удаление информации о пользователе")
    public void removeById(@Parameter(description = "идентификатор пользователя", example = "5faff021-0f03-4667-9aea-e6d643705437", required = true) @PathVariable String id) {
        service.remove(id);
    }
}
