package com.analytics.dota.mapper;

import com.analytics.dota.db.model.AuthApiKey;
import com.analytics.dota.model.request.AuthApiKeyRequestDto;
import com.analytics.dota.model.response.AuthApiKeyResponseDto;
import org.mapstruct.Mapper;
import org.mapstruct.ReportingPolicy;

import java.time.LocalDateTime;
import java.time.LocalTime;

@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.IGNORE, imports = {LocalDateTime.class, LocalTime.class})
public interface AuthApiKeyModelMapper {

    AuthApiKey authApiKeyRequestDtoToAuthApiKey(AuthApiKeyRequestDto authApiKeyRequestDto);

    AuthApiKeyRequestDto authApiKeyToAuthApiKeyRequestDto(AuthApiKey authApiKey);

    AuthApiKeyResponseDto authApiKeyToAuthApiKeyResponseDto(AuthApiKey authApiKey);
}
