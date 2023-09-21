package com.analytics.dota.mapper;

import com.analytics.dota.db.model.ProTeamOfficialPickBan;
import com.analytics.dota.model.request.ProTeamOfficialPickBanRequestDto;
import com.analytics.dota.model.response.ProTeamOfficialPickBanResponseDto;
import org.mapstruct.Mapper;
import org.mapstruct.ReportingPolicy;

import java.time.LocalDateTime;
import java.time.LocalTime;

@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.IGNORE, imports = {LocalDateTime.class, LocalTime.class})
public interface ProTeamOfficialPickBanModelMapper extends BaseMapper {

    ProTeamOfficialPickBanRequestDto proTeamOfficialPickBanToProTeamOfficialPickBanRequestDto(ProTeamOfficialPickBan proTeamOfficialPickBan);

    ProTeamOfficialPickBanResponseDto proTeamOfficialPickBanToProTeamOfficialPickBanResponseDto(ProTeamOfficialPickBan proTeamOfficialPickBan);

    ProTeamOfficialPickBan proTeamOfficialPickBanRequestDtoToProTeamOfficialPickBan(ProTeamOfficialPickBanRequestDto proTeamOfficialPickBanRequestDto);
}
