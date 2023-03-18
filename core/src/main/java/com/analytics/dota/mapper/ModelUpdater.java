package com.analytics.dota.mapper;

import com.analytics.dota.db.model.*;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;
import org.mapstruct.ReportingPolicy;

import java.time.LocalDateTime;

@Mapper(
        componentModel = "spring",
        unmappedTargetPolicy = ReportingPolicy.IGNORE,
        imports = {LocalDateTime.class}
)
public interface ModelUpdater {
    @Mapping(target = "createDate", ignore = true)
    @Mapping(target = "modifDate", expression = "java(LocalDateTime.now())")
    void proTeam(@MappingTarget ProTeam target, ProTeam source);

    @Mapping(target = "createDate", ignore = true)
    @Mapping(target = "modifDate", expression = "java(LocalDateTime.now())")
    void item(@MappingTarget Item target, Item source);

    @Mapping(target = "createDate", ignore = true)
    @Mapping(target = "modifDate", expression = "java(LocalDateTime.now())")
    void hero(@MappingTarget Hero target, Hero source);

    @Mapping(target = "createDate", ignore = true)
    @Mapping(target = "modifDate", expression = "java(LocalDateTime.now())")
    void event(@MappingTarget Event target, Event source);

    @Mapping(target = "createDate", ignore = true)
    @Mapping(target = "modifDate", expression = "java(LocalDateTime.now())")
    void proPlayer(@MappingTarget ProPlayer target, ProPlayer source);

    @Mapping(target = "createDate", ignore = true)
    @Mapping(target = "modifDate", expression = "java(LocalDateTime.now())")
    void proTeamRoster(@MappingTarget ProTeamRoster target, ProTeamRoster source);

    @Mapping(target = "createDate", ignore = true)
    @Mapping(target = "modifDate", expression = "java(LocalDateTime.now())")
    void proTeamOfficialMatch(@MappingTarget ProTeamOfficialMatch target, ProTeamOfficialMatch source);

    @Mapping(target = "createDate", ignore = true)
    @Mapping(target = "modifDate", expression = "java(LocalDateTime.now())")
    void proPlayerOfficialMatch(@MappingTarget ProPlayerOfficialMatch target, ProPlayerOfficialMatch source);
}
