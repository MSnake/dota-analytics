package com.analytics.dota.mapper;

import com.analytics.dota.db.model.auth.User;
import com.analytics.dota.model.request.auth.UserRequestDto;
import com.analytics.dota.model.request.auth.UserUpdateRequestDto;
import com.analytics.dota.model.response.auth.UserResponseDto;
import org.mapstruct.Mapper;
import org.mapstruct.ReportingPolicy;

import java.time.LocalDateTime;
import java.time.LocalTime;

@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.IGNORE, imports = {LocalDateTime.class, LocalTime.class})
public interface UserModelMapper {

    User userRequestDtoToUser(UserRequestDto userRequestDto);

    User userUpdateRequestDtoToUser(UserUpdateRequestDto userUpdateRequestDto);

    UserRequestDto userToUserRequestDto(User user);

    UserResponseDto userToUserResponseDto(User user);
}
