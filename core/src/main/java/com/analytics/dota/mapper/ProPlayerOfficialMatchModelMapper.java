package com.analytics.dota.mapper;

import com.analytics.dota.db.model.ProPlayerOfficialMatch;
import com.analytics.dota.model.opendota.matches.MatchPlayerInfo;
import com.analytics.dota.model.request.ProPlayerOfficialMatchRequestDto;
import com.analytics.dota.model.response.ProPlayerOfficialMatchResponseDto;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.ReportingPolicy;

import java.time.LocalDateTime;
import java.time.LocalTime;

@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.IGNORE, imports = {LocalDateTime.class, LocalTime.class})
public interface ProPlayerOfficialMatchModelMapper extends BaseMapper {

    @Mapping(target = "duration", source = "matchPlayerInfo.duration", qualifiedByName = "longToLocalTime")
    @Mapping(target = "matchDate", source = "matchPlayerInfo.startTime", qualifiedByName = "instantToLocalDateTime")
    @Mapping(target = "winPredict", source = "matchPlayerInfo.predVict", defaultValue = "false")
    @Mapping(target = "radiantTeam", source = "matchPlayerInfo.isRadiant")
    @Mapping(target = "xpm", source = "matchPlayerInfo.xpPerMin")
    @Mapping(target = "gpm", source = "matchPlayerInfo.goldPerMin")
    @Mapping(target = "apm", source = "matchPlayerInfo.actionsPerMin")
    @Mapping(target = "ping", source = "matchPlayerInfo.pings")
    @Mapping(target = "takedFirstBlood", source = "matchPlayerInfo.firstbloodClaimed")
    @Mapping(target = "stunDuration", source = "matchPlayerInfo.stuns")
    @Mapping(target = "randomed", defaultValue = "false")
    @Mapping(target = "repicked", defaultValue = "false")
    @Mapping(target = "id", ignore = true)
    @Mapping(target = "heroId", ignore = true)
    ProPlayerOfficialMatch matchPlayerInfoToProPlayerOfficialMatch(MatchPlayerInfo matchPlayerInfo);

    // ProPlayerOfficialMatch Mappers
    ProPlayerOfficialMatch proPlayerOfficialMatchRequestDtoToProPlayerOfficialMatch(ProPlayerOfficialMatchRequestDto proPlayerOfficialMatchRequestDto);

    ProPlayerOfficialMatchRequestDto proPlayerOfficialMatchToProPlayerOfficialMatchRequestDto(ProPlayerOfficialMatch proPlayerOfficialMatch);

    ProPlayerOfficialMatchResponseDto proPlayerOfficialMatchToProPlayerOfficialMatchResponseDto(ProPlayerOfficialMatch proPlayerOfficialMatch);
}
