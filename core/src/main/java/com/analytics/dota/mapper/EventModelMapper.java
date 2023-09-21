package com.analytics.dota.mapper;

import com.analytics.dota.db.model.Event;
import com.analytics.dota.model.opendota.LeagueInfo;
import com.analytics.dota.model.request.EventRequestDto;
import com.analytics.dota.model.response.EventResponseDto;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.ReportingPolicy;

import java.time.LocalDateTime;
import java.time.LocalTime;

@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.IGNORE, imports = {LocalDateTime.class, LocalTime.class})
public interface EventModelMapper {

    Event eventRequestDtoToEvent(EventRequestDto eventRequestDto);

    EventRequestDto eventToEventRequestDto(Event event);

    EventResponseDto eventToEventResponseDto(Event event);

    @Mapping(target = "eventId", source = "leagueInfo.leagueId")
    @Mapping(target = "id", ignore = true)
    Event leagueInfoToEvent(LeagueInfo leagueInfo);
}
