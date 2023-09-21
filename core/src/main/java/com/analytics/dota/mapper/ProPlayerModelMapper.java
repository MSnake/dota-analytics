package com.analytics.dota.mapper;

import com.analytics.dota.db.model.ProPlayer;
import com.analytics.dota.model.request.ProPlayerRequestDto;
import com.analytics.dota.model.response.ProPlayerResponseDto;
import org.mapstruct.Mapper;
import org.mapstruct.ReportingPolicy;

import java.time.LocalDateTime;
import java.time.LocalTime;

@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.IGNORE, imports = {LocalDateTime.class, LocalTime.class})
public interface ProPlayerModelMapper extends BaseMapper {

    ProPlayer proPlayerRequestDtoToProPlayer(ProPlayerRequestDto proPlayer);

    ProPlayerRequestDto proPlayerToProPlayerRequestDto(ProPlayer proPlayer);

    ProPlayerResponseDto proPlayerToProPlayerResponseDto(ProPlayer proPlayer);
}
