package com.analytics.dota.mapper;

import com.analytics.dota.db.model.ProTeam;
import com.analytics.dota.db.model.ProTeamOfficialMatch;
import com.analytics.dota.model.opendota.ProMatchInfo;
import com.analytics.dota.model.opendota.TeamInfo;
import com.analytics.dota.model.request.ProTeamOfficialMatchRequestDto;
import com.analytics.dota.model.request.ProTeamRequestDto;
import com.analytics.dota.model.response.ProTeamOfficialMatchResponseDto;
import com.analytics.dota.model.response.ProTeamResponseDto;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.ReportingPolicy;

import java.time.LocalDateTime;
import java.time.LocalTime;

@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.IGNORE, imports = {LocalDateTime.class, LocalTime.class})
public interface ProTeamOfficialMatchModelMapper extends BaseMapper {

    ProTeamOfficialMatch proTeamOfficialMatchRequestDtoToProTeamOfficialMatch(ProTeamOfficialMatchRequestDto proTeamOfficialMatchRequestDto);

    ProTeamOfficialMatchRequestDto proTeamOfficialMatchToProTeamOfficialMatchRequestDto(ProTeamOfficialMatch proTeamOfficialMatch);

    ProTeamOfficialMatchResponseDto proTeamOfficialMatchToProTeamOfficialMatchResponseDto(ProTeamOfficialMatch proTeamOfficialMatch);

    @Mapping(target = "matchDate", source = "proMatchInfo.startTime", qualifiedByName = "instantToLocalDateTime")
    @Mapping(target = "eventName", source = "proMatchInfo.leagueName")
    @Mapping(target = "duration", source = "proMatchInfo.duration", qualifiedByName = "longToLocalTime")
    @Mapping(target = "id", ignore = true)
    @Mapping(target = "direTeamId", ignore = true)
    @Mapping(target = "radiantTeamId", ignore = true)
    ProTeamOfficialMatch proMatchInfoToProTeamOfficialMatch(ProMatchInfo proMatchInfo);
}
