package com.analytics.dota.mapper;

import com.analytics.dota.db.model.MatchFormat;
import com.analytics.dota.model.request.MatchFormatRequestDto;
import com.analytics.dota.model.response.MatchFormatResponseDto;
import org.mapstruct.Mapper;
import org.mapstruct.ReportingPolicy;

import java.time.LocalDateTime;
import java.time.LocalTime;

@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.IGNORE, imports = {LocalDateTime.class, LocalTime.class})
public interface MatchFormatModelMapper extends BaseMapper {

    MatchFormat matchFormatRequestDtoToMatchFormat(MatchFormatRequestDto matchFormatRequestDto);

    MatchFormatRequestDto matchFormatToMatchFormatRequestDto(MatchFormat matchFormat);

    MatchFormatResponseDto matchFormatToMatchFormatResponseDto(MatchFormat matchFormat);
}
