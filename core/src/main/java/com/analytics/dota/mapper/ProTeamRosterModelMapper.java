package com.analytics.dota.mapper;

import com.analytics.dota.db.model.ProTeamRoster;
import com.analytics.dota.model.request.ProTeamRosterRequestDto;
import com.analytics.dota.model.response.ProTeamRosterResponseDto;
import org.mapstruct.Mapper;
import org.mapstruct.ReportingPolicy;

import java.time.LocalDateTime;
import java.time.LocalTime;

@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.IGNORE, imports = {LocalDateTime.class, LocalTime.class})
public interface ProTeamRosterModelMapper extends BaseMapper {

    ProTeamRoster proTeamRosterRequestDtoToProTeamRoster(ProTeamRosterRequestDto proTeamRosterRequestDto);

    ProTeamRosterRequestDto proTeamRosterToProTeamRosterRequestDto(ProTeamRoster proTeamRoster);

    ProTeamRosterResponseDto proTeamRosterToProTeamRosterResponseDto(ProTeamRoster proTeamRoster);
}
