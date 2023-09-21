package com.analytics.dota.mapper;

import com.analytics.dota.db.model.MatchCalendar;
import com.analytics.dota.model.request.MatchCalendarRequestDto;
import com.analytics.dota.model.response.MatchCalendarResponseDto;
import org.mapstruct.Mapper;
import org.mapstruct.ReportingPolicy;

import java.time.LocalDateTime;
import java.time.LocalTime;

@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.IGNORE, imports = {LocalDateTime.class, LocalTime.class})
public interface MatchCalendarModelMapper extends BaseMapper {

    MatchCalendar matchCalendarRequestDtoToMatchCalendar(MatchCalendarRequestDto matchCalendarRequestDto);

    MatchCalendarRequestDto matchCalendarToMatchCalendarRequestDto(MatchCalendar matchCalendar);

    MatchCalendarResponseDto matchCalendarToMatchCalendarResponseDto(MatchCalendar matchCalendar);
}
