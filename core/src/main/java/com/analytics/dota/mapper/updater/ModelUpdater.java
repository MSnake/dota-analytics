package com.analytics.dota.mapper.updater;

import com.analytics.dota.db.model.Event;
import com.analytics.dota.db.model.FileMetadata;
import com.analytics.dota.db.model.Hero;
import com.analytics.dota.db.model.Item;
import com.analytics.dota.db.model.MatchCalendar;
import com.analytics.dota.db.model.MatchFormat;
import com.analytics.dota.db.model.ProPlayer;
import com.analytics.dota.db.model.ProPlayerOfficialMatch;
import com.analytics.dota.db.model.ProTeam;
import com.analytics.dota.db.model.ProTeamOfficialMatch;
import com.analytics.dota.db.model.ProTeamOfficialPickBan;
import com.analytics.dota.db.model.ProTeamRoster;
import com.analytics.dota.db.model.auth.AuthApiKey;
import com.analytics.dota.db.model.auth.User;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;
import org.mapstruct.ReportingPolicy;

import java.time.LocalDateTime;

@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.IGNORE, imports = {LocalDateTime.class})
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
    void matchFormat(@MappingTarget MatchFormat target, MatchFormat source);

    @Mapping(target = "createDate", ignore = true)
    @Mapping(target = "modifDate", expression = "java(LocalDateTime.now())")
    void matchCalendar(@MappingTarget MatchCalendar target, MatchCalendar source);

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

    @Mapping(target = "createDate", ignore = true)
    @Mapping(target = "modifDate", expression = "java(LocalDateTime.now())")
    void proTeamOfficialPickBan(@MappingTarget ProTeamOfficialPickBan target, ProTeamOfficialPickBan source);

    @Mapping(target = "createDate", ignore = true)
    @Mapping(target = "modifDate", expression = "java(LocalDateTime.now())")
    void fileMetadata(@MappingTarget FileMetadata target, FileMetadata source);

    @Mapping(target = "createDate", ignore = true)
    @Mapping(target = "modifDate", expression = "java(LocalDateTime.now())")
    void authApiKey(@MappingTarget AuthApiKey target, AuthApiKey source);

    @Mapping(target = "createDate", ignore = true)
    @Mapping(target = "modifDate", expression = "java(LocalDateTime.now())")
    void user(@MappingTarget User target, User source);
}
