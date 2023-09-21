package com.analytics.dota.service;

import com.analytics.dota.db.dao.ProTeamStatisticRepository;
import com.analytics.dota.db.model.ProTeamOfficialMatch;
import com.analytics.dota.db.model.ProTeamStatistic;
import com.analytics.dota.db.model.query.ProTeamPicksBansStatisticInfo;
import com.analytics.dota.mapper.StatisticModelMapper;
import com.analytics.dota.model.TeamSeriesResult;
import com.analytics.dota.model.TeamsVersusSeriesResult;
import com.analytics.dota.utils.NotFoundException;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.util.ObjectUtils;
import org.springframework.util.StringUtils;

import java.time.LocalDateTime;
import java.time.temporal.ChronoUnit;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Slf4j
public class ProTeamStatisticService {

    private static final Integer HOUR_VERSUS_PERIOD = 10;

    private final ProTeamStatisticRepository repository;
    private final ProTeamOfficialMatchService proTeamOfficialMatchService;
    private final StatisticModelMapper mapper;

    public ProTeamStatistic getById(@NotBlank String id) {
        return repository.findById(id).orElseThrow(() -> new NotFoundException("Not found pro team statistic for team with id = " + id));
    }

    public List<TeamsVersusSeriesResult> findVersusHistory(@NotBlank String firstTeamId, @NotBlank String secondTeamId) {
        List<ProTeamOfficialMatch> versusHistory = proTeamOfficialMatchService.findVersusHistory(firstTeamId, secondTeamId);
        if (versusHistory.isEmpty())
            throw new NotFoundException("Not found versus history for teams: " + firstTeamId + ", " + secondTeamId);
        return getVersusSeriesResults(firstTeamId, secondTeamId, groupMatchesBySeries(versusHistory));
    }

    public List<TeamsVersusSeriesResult> getVersusSeriesResults(String firstTeamId, String secondTeamId,
                                                                Map<LocalDateTime, List<ProTeamOfficialMatch>> groupedMatchesBySeries) {
        return groupedMatchesBySeries.keySet().stream().map(dateTime -> {
            List<ProTeamOfficialMatch> vsPerTimeHistory = groupedMatchesBySeries.get(dateTime);
            if (ObjectUtils.isEmpty(vsPerTimeHistory)) return null;
            TeamsVersusSeriesResult versusResult = createTeamsVersusSeriesResultTemplate(firstTeamId, secondTeamId, dateTime);
            groupedMatchesBySeries.get(dateTime).forEach(data -> {
                if (!StringUtils.hasText(versusResult.getEventId())) {
                    versusResult.setEventId(data.getEventId());
                }
                String matchWinner = data.getRadiantWin() ? data.getRadiantTeamId() : data.getDireTeamId();
                if (StringUtils.hasText(matchWinner) && matchWinner.equalsIgnoreCase(versusResult.getFirstTeamResult().getTeamId())) {
                    versusResult.getFirstTeamResult().setScore(versusResult.getFirstTeamResult().getScore() + 1);
                } else {
                    versusResult.getSecondTeamResult().setScore(versusResult.getSecondTeamResult().getScore() + 1);
                }
            });
            return versusResult;
        }).filter(Objects::nonNull).toList();

    }

    public Map<LocalDateTime, List<ProTeamOfficialMatch>> groupMatchesBySeries(List<ProTeamOfficialMatch> versusHistory) {
        return versusHistory.stream()
                .filter(data -> data.getMatchDate() != null)
                .sorted(Comparator.comparing(ProTeamOfficialMatch::getMatchDate))
                .collect(Collectors.groupingBy(data -> {
                    int hour = data.getMatchDate().getHour();
                    int hourOver = hour % HOUR_VERSUS_PERIOD;
                    return data.getMatchDate().truncatedTo(ChronoUnit.HOURS).withHour(hour - hourOver);
                }));
    }

    public List<ProTeamPicksBansStatisticInfo> findProTeamPickBansStatistic(@NotBlank String proTeamId, @NotNull Boolean isPick, @NotNull Integer topCount) {
        return repository.findProTeamPickBansStatistic(proTeamId, isPick, topCount).stream().map(mapper::proTeamPicksBansStatisticInfoRSToProTeamPicksBansStatisticInfo).toList();
    }

    private TeamsVersusSeriesResult createTeamsVersusSeriesResultTemplate(@NotBlank String firstId, @NotBlank String secondId, @NotNull LocalDateTime matchDate) {
        TeamsVersusSeriesResult result = new TeamsVersusSeriesResult();
        result.setFirstTeamResult(new TeamSeriesResult(firstId, 0));
        result.setSecondTeamResult(new TeamSeriesResult(secondId, 0));
        result.setMatchDate(matchDate.toLocalDate());
        return result;
    }
}
