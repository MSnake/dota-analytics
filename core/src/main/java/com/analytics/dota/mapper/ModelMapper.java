package com.analytics.dota.mapper;

import com.analytics.dota.db.model.Event;
import com.analytics.dota.db.model.Hero;
import com.analytics.dota.db.model.Item;
import com.analytics.dota.db.model.MatchCalendar;
import com.analytics.dota.db.model.MatchFormat;
import com.analytics.dota.db.model.ProPlayer;
import com.analytics.dota.db.model.ProPlayerOfficialMatch;
import com.analytics.dota.db.model.ProPlayerStatistic;
import com.analytics.dota.db.model.ProTeam;
import com.analytics.dota.db.model.ProTeamOfficialMatch;
import com.analytics.dota.db.model.ProTeamOfficialPickBan;
import com.analytics.dota.db.model.ProTeamRoster;
import com.analytics.dota.db.model.ProTeamStatistic;
import com.analytics.dota.db.model.query.ProPlayerHeroStatInfo;
import com.analytics.dota.db.model.query.ProPlayerHeroStatInfoRS;
import com.analytics.dota.db.model.query.ProTeamPicksBansStatisticInfo;
import com.analytics.dota.db.model.query.ProTeamPicksBansStatisticInfoRS;
import com.analytics.dota.model.ProTeamPicksBansStatistic;
import com.analytics.dota.model.ProTeamPlayerHeroesStatistic;
import com.analytics.dota.model.TeamsVersusSeriesResult;
import com.analytics.dota.model.opendota.HeroInfo;
import com.analytics.dota.model.opendota.ItemInfo;
import com.analytics.dota.model.opendota.LeagueInfo;
import com.analytics.dota.model.opendota.ProMatchInfo;
import com.analytics.dota.model.opendota.TeamInfo;
import com.analytics.dota.model.opendota.matches.MatchPlayerInfo;
import com.analytics.dota.model.request.EventRequestDto;
import com.analytics.dota.model.request.HeroRequestDto;
import com.analytics.dota.model.request.ItemRequestDto;
import com.analytics.dota.model.request.MatchCalendarRequestDto;
import com.analytics.dota.model.request.MatchFormatRequestDto;
import com.analytics.dota.model.request.ProPlayerOfficialMatchRequestDto;
import com.analytics.dota.model.request.ProPlayerRequestDto;
import com.analytics.dota.model.request.ProTeamOfficialMatchRequestDto;
import com.analytics.dota.model.request.ProTeamOfficialPickBanRequestDto;
import com.analytics.dota.model.request.ProTeamRequestDto;
import com.analytics.dota.model.request.ProTeamRosterRequestDto;
import com.analytics.dota.model.response.EventResponseDto;
import com.analytics.dota.model.response.HeroResponseDto;
import com.analytics.dota.model.response.ItemResponseDto;
import com.analytics.dota.model.response.MatchCalendarResponseDto;
import com.analytics.dota.model.response.MatchFormatResponseDto;
import com.analytics.dota.model.response.ProPlayerHeroStatInfoResponseDto;
import com.analytics.dota.model.response.ProPlayerOfficialMatchResponseDto;
import com.analytics.dota.model.response.ProPlayerResponseDto;
import com.analytics.dota.model.response.ProPlayerStatisticResponseDto;
import com.analytics.dota.model.response.ProTeamOfficialMatchResponseDto;
import com.analytics.dota.model.response.ProTeamOfficialPickBanResponseDto;
import com.analytics.dota.model.response.ProTeamPicksBansStatisticResponseDto;
import com.analytics.dota.model.response.ProTeamPlayerHeroesStatisticResponseDto;
import com.analytics.dota.model.response.ProTeamResponseDto;
import com.analytics.dota.model.response.ProTeamRosterResponseDto;
import com.analytics.dota.model.response.ProTeamStatisticResponseDto;
import com.analytics.dota.model.response.versus.TeamsVersusSeriesResultResponseDto;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Named;
import org.mapstruct.ReportingPolicy;

import java.time.Instant;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.ZoneOffset;

@Mapper(
        componentModel = "spring",
        unmappedTargetPolicy = ReportingPolicy.IGNORE,
        imports = {LocalDateTime.class, LocalTime.class}
)
public interface ModelMapper {

    // ProTeam Mappers
    ProTeam proTeamRequestDtoToProTeam(ProTeamRequestDto proTeamRequestDto);

    ProTeamRequestDto proTeamToProTeamRequestDto(ProTeam proTeam);

    ProTeamResponseDto proTeamToProTeamResponseDto(ProTeam proTeam);

    @Mapping(target = "id", ignore = true)
    ProTeam teamInfoToProTeam(TeamInfo teamInfo);

    // ProPlayer Mappers
    ProPlayer proPlayerRequestDtoToProPlayer(ProPlayerRequestDto proPlayer);

    ProPlayerRequestDto proPlayerToProPlayerRequestDto(ProPlayer proPlayer);

    ProPlayerResponseDto proPlayerToProPlayerResponseDto(ProPlayer proPlayer);

    // ProTeamRoster Mappers
    ProTeamRoster proTeamRosterRequestDtoToProTeamRoster(ProTeamRosterRequestDto proTeamRosterRequestDto);

    ProTeamRosterRequestDto proTeamRosterToProTeamRosterRequestDto(ProTeamRoster proTeamRoster);

    ProTeamRosterResponseDto proTeamRosterToProTeamRosterResponseDto(ProTeamRoster proTeamRoster);

    // Item Mappers
    Item itemRequestDtoToItem(ItemRequestDto itemRequestDto);

    ItemRequestDto itemToItemRequestDto(Item item);

    ItemResponseDto itemToItemResponseDto(Item item);

    @Mapping(target = "itemId", source = "itemInfo.id")
    @Mapping(target = "name", source = "itemInfo.dname")
    @Mapping(target = "imageUrl", source = "itemInfo.img")
    @Mapping(target = "id", ignore = true)
    Item itemInfoToItem(ItemInfo itemInfo);

    // Hero Mappers
    Hero heroRequestDtoToHero(HeroRequestDto heroRequestDto);

    HeroRequestDto heroToHeroRequestDto(Hero hero);

    HeroResponseDto heroToHeroResponseDto(Hero hero);

    @Mapping(target = "heroId", source = "heroInfo.id")
    @Mapping(target = "name", source = "heroInfo.localizedName")
    @Mapping(target = "imageUrl", source = "heroInfo.img")
    @Mapping(target = "iconUrl", source = "heroInfo.icon")
    @Mapping(target = "id", ignore = true)
    Hero heroInfoToHero(HeroInfo heroInfo);

    // Event Mappers
    Event eventRequestDtoToEvent(EventRequestDto eventRequestDto);

    EventRequestDto eventToEventRequestDto(Event event);

    EventResponseDto eventToEventResponseDto(Event event);

    @Mapping(target = "eventId", source = "leagueInfo.leagueId")
    @Mapping(target = "id", ignore = true)
    Event leagueInfoToEvent(LeagueInfo leagueInfo);

    // Match Format Mappers
    MatchFormat matchFormatRequestDtoToMatchFormat(MatchFormatRequestDto matchFormatRequestDto);

    MatchFormatRequestDto matchFormatToMatchFormatRequestDto(MatchFormat matchFormat);

    MatchFormatResponseDto matchFormatToMatchFormatResponseDto(MatchFormat matchFormat);

    // Match Calendar Mappers
    MatchCalendar matchCalendarRequestDtoToMatchCalendar(MatchCalendarRequestDto matchCalendarRequestDto);

    MatchCalendarRequestDto matchCalendarToMatchCalendarRequestDto(MatchCalendar matchCalendar);

    MatchCalendarResponseDto matchCalendarToMatchCalendarResponseDto(MatchCalendar matchCalendar);

    // ProTeamOfficialMatch Mappers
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

    TeamsVersusSeriesResultResponseDto teamsVersusSeriesResultToTeamsVersusSeriesResultResponseDto(TeamsVersusSeriesResult teamsVersusSeriesResult);

    //  ProTeamOfficialPickBan Mappers
    ProTeamOfficialPickBanRequestDto proTeamOfficialPickBanToProTeamOfficialPickBanRequestDto(ProTeamOfficialPickBan proTeamOfficialPickBan);

    ProTeamOfficialPickBanResponseDto proTeamOfficialPickBanToProTeamOfficialPickBanResponseDto(ProTeamOfficialPickBan proTeamOfficialPickBan);

    ProTeamOfficialPickBan proTeamOfficialPickBanRequestDtoToProTeamOfficialPickBan(ProTeamOfficialPickBanRequestDto proTeamOfficialPickBanRequestDto);

    // Views Mappers
    ProTeamStatisticResponseDto proTeamStatisticToProTeamStatisticResponseDto(ProTeamStatistic proTeamStatistic);

    ProPlayerStatisticResponseDto proPlayerStatisticToProPlayerStatisticResponseDto(ProPlayerStatistic proPlayerStatistic);


    ProTeamPlayerHeroesStatisticResponseDto proTeamPlayerHeroesStatisticResponseDtoToProPlayerStatisticResponseDto(ProTeamPlayerHeroesStatistic proTeamPlayerHeroesStatistic);


    ProPlayerHeroStatInfoResponseDto proPlayerHeroStatInfoToProPlayerHeroStatInfoResponseDto(ProPlayerHeroStatInfo proPlayerHeroStatInfo);

    ProPlayerHeroStatInfo proPlayerHeroStatInfoRSToProPlayerHeroStatInfo(ProPlayerHeroStatInfoRS proPlayerHeroStatInfoRS);

    ProTeamPicksBansStatisticInfo proTeamPicksBansStatisticInfoRSToProTeamPicksBansStatisticInfo(ProTeamPicksBansStatisticInfoRS proTeamPicksBansStatisticInfoRS);

    ProTeamPicksBansStatisticResponseDto proTeamPicksBansStatisticToProTeamPicksBansStatisticResponseDto(ProTeamPicksBansStatistic proTeamPicksBansStatistic);

    @Named("longToLocalTime")
    default LocalTime longToLocalTime(Long duration) {
        return LocalTime.ofSecondOfDay(duration);
    }

    @Named("instantToLocalDateTime")
    default LocalDateTime instantToLocalDateTime(Instant instant) {
        return LocalDateTime.ofInstant(instant, ZoneOffset.UTC);
    }

    @Named("localDateTimeToInstant")
    default Instant localDateTimeToInstant(LocalDateTime localDateTime) {
        return localDateTime.toInstant(ZoneOffset.UTC);
    }

}
