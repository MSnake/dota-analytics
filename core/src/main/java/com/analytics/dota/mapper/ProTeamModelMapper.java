package com.analytics.dota.mapper;

import com.analytics.dota.db.model.ProTeam;
import com.analytics.dota.model.opendota.TeamInfo;
import com.analytics.dota.model.request.ProTeamRequestDto;
import com.analytics.dota.model.response.ProTeamResponseDto;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.ReportingPolicy;

import java.time.LocalDateTime;
import java.time.LocalTime;

@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.IGNORE, imports = {LocalDateTime.class, LocalTime.class})
public interface ProTeamModelMapper extends BaseMapper {
    ProTeam proTeamRequestDtoToProTeam(ProTeamRequestDto proTeamRequestDto);

    ProTeamRequestDto proTeamToProTeamRequestDto(ProTeam proTeam);

    ProTeamResponseDto proTeamToProTeamResponseDto(ProTeam proTeam);

    @Mapping(target = "id", ignore = true)
    ProTeam teamInfoToProTeam(TeamInfo teamInfo);
}
