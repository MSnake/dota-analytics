package com.analytics.dota.db.dao;

import com.analytics.dota.db.model.MatchCalendar;
import jakarta.validation.constraints.NotNull;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface MatchCalendarRepository extends JpaRepository<MatchCalendar, String> {

    List<MatchCalendar> findAllByEventDateAfter(@NotNull LocalDateTime date);

    List<MatchCalendar> findAllByEventId(@NotNull String eventId);

    List<MatchCalendar> findAllByEventIdAndEventDateAfter(@NotNull String eventId, @NotNull LocalDateTime date);

    List<MatchCalendar> findAllByFirstTeamId(@NotNull String teamId);

    List<MatchCalendar> findAllByFirstTeamIdOrSecondTeamId(@NotNull String firstTeamId, @NotNull String secondTeamId);

    List<MatchCalendar> findAllByFirstTeamIdOrSecondTeamIdAndEventDateAfter(@NotNull String firstTeamId, @NotNull String secondTeamId, @NotNull LocalDateTime date);

    @Query(value = "select * from match_calendar a where (a.first_team_id = :firstTeamId and a.second_team_id = :secondTeamId) or " +
            "(a.first_team_id = :secondTeamId and a.second_team_id = :firstTeamId)" +
            "and a.event_id = :eventId and event_date = :eventDate", nativeQuery = true)
    List<MatchCalendar> findBySameMatch(@NotNull String firstTeamId, @NotNull String secondTeamId, @NotNull String eventId, @NotNull LocalDateTime eventDate);
}
