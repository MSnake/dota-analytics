package com.analytics.dota.mapper;

import com.analytics.dota.db.model.ProPlayerStatistic;
import com.analytics.dota.db.model.ProTeamStatistic;
import com.analytics.dota.db.model.query.ProPlayerHeroStatInfo;
import com.analytics.dota.db.model.query.ProTeamPicksBansStatisticInfo;
import com.analytics.dota.db.model.query.ProTeamPicksBansStatisticInfoRS;
import com.analytics.dota.model.ProTeamPicksBansStatistic;
import com.analytics.dota.model.ProTeamPlayerHeroesStatistic;
import com.analytics.dota.model.TeamsVersusSeriesResult;
import com.analytics.dota.model.response.ProPlayerHeroStatInfoResponseDto;
import com.analytics.dota.model.response.ProPlayerStatisticResponseDto;
import com.analytics.dota.model.response.ProTeamPicksBansStatisticResponseDto;
import com.analytics.dota.model.response.ProTeamPlayerHeroesStatisticResponseDto;
import com.analytics.dota.model.response.ProTeamStatisticResponseDto;
import com.analytics.dota.model.response.versus.TeamsVersusSeriesResultResponseDto;
import org.mapstruct.Mapper;
import org.mapstruct.ReportingPolicy;

import java.time.LocalDateTime;
import java.time.LocalTime;

@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.IGNORE, imports = {LocalDateTime.class, LocalTime.class})
public interface StatisticModelMapper extends BaseMapper {

    TeamsVersusSeriesResultResponseDto teamsVersusSeriesResultToTeamsVersusSeriesResultResponseDto(TeamsVersusSeriesResult teamsVersusSeriesResult);

    ProTeamStatisticResponseDto proTeamStatisticToProTeamStatisticResponseDto(ProTeamStatistic proTeamStatistic);

    ProPlayerStatisticResponseDto proPlayerStatisticToProPlayerStatisticResponseDto(ProPlayerStatistic proPlayerStatistic);

    ProTeamPicksBansStatisticInfo proTeamPicksBansStatisticInfoRSToProTeamPicksBansStatisticInfo(ProTeamPicksBansStatisticInfoRS proTeamPicksBansStatisticInfoRS);

    ProTeamPicksBansStatisticResponseDto proTeamPicksBansStatisticToProTeamPicksBansStatisticResponseDto(ProTeamPicksBansStatistic proTeamPicksBansStatistic);

    ProTeamPlayerHeroesStatisticResponseDto proTeamPlayerHeroesStatisticResponseDtoToProPlayerStatisticResponseDto(ProTeamPlayerHeroesStatistic proTeamPlayerHeroesStatistic);

    ProPlayerHeroStatInfoResponseDto proPlayerHeroStatInfoToProPlayerHeroStatInfoResponseDto(ProPlayerHeroStatInfo proPlayerHeroStatInfo);
}
