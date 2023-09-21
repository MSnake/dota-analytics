package com.analytics.dota.mapper;

import com.analytics.dota.db.model.query.ProPlayerHeroStatInfo;
import com.analytics.dota.db.model.query.ProPlayerHeroStatInfoRS;
import org.mapstruct.Mapper;
import org.mapstruct.ReportingPolicy;

import java.time.LocalDateTime;
import java.time.LocalTime;

@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.IGNORE, imports = {LocalDateTime.class, LocalTime.class})
public interface ResultSetModelMapper extends BaseMapper {

    ProPlayerHeroStatInfo proPlayerHeroStatInfoRSToProPlayerHeroStatInfo(ProPlayerHeroStatInfoRS proPlayerHeroStatInfoRS);
}
