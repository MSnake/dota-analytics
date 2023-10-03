package com.analytics.dota.service.processing;

import com.analytics.dota.db.model.ProPlayerOfficialMatch;
import com.analytics.dota.db.model.ProTeam;
import com.analytics.dota.db.model.ProTeamOfficialMatch;
import com.analytics.dota.db.model.ProTeamRoster;
import com.analytics.dota.service.ProPlayerOfficialMatchService;
import com.analytics.dota.service.ProPlayerService;
import com.analytics.dota.service.ProTeamOfficialMatchService;
import com.analytics.dota.service.ProTeamRosterService;
import com.analytics.dota.service.ProTeamService;
import jakarta.transaction.Transactional;
import jakarta.validation.constraints.NotBlank;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

@Slf4j
@Service
@RequiredArgsConstructor
public class DataLogicService {

    private final ProTeamService proTeamService;
    private final ProTeamOfficialMatchService proTeamOfficialMatchService;
    private final ProPlayerOfficialMatchService proPlayerOfficialMatchService;
    private final ProTeamRosterService proTeamRosterService;
    private final ProPlayerService proPlayerService;


    @Transactional
    public void removeTeamData(@NotBlank String teamId) {
        log.info("DataLogicService::removeTeamData for team id = {}", teamId);
        ProTeam proTeam = proTeamService.getById(teamId);
        List<ProTeamOfficialMatch> proTeamMatches = proTeamOfficialMatchService.findByTeamId(teamId);
        proTeamMatches.stream().map(ProTeamOfficialMatch::getId).forEach(proTeamOfficialMatchService::remove);
        List<String> playerToDelete = clearTeamRoster(proTeam.getId());
        playerToDelete.forEach(playerId -> {
            List<ProPlayerOfficialMatch> proPlayerMatches = proPlayerOfficialMatchService.findByProPlayerId(playerId);
            proPlayerMatches.forEach(ppm -> proTeamOfficialMatchService.remove(ppm.getProTeamOfficialMatchId()));
            proPlayerService.remove(playerId);
        });
        proTeamService.remove(proTeam.getId());
    }

    /**
     * Удаление записей о составе про команды
     *
     * @param teamId идентификатор про команды
     * @return список игроков, которые входили только в удаленную команду
     */
    private List<String> clearTeamRoster(@NotBlank String teamId) {
        // Ищем инфу о составе команды
        List<ProTeamRoster> teamRosters = proTeamRosterService.findByTeamId(teamId);
        List<String> teamProPlayerIds = teamRosters.stream().map(ProTeamRoster::getProPlayerId).distinct().toList();
        // Записи о том куда входили/ят игроки, которые были в составе интересующей нас команды
        List<ProTeamRoster> rosterForPlayers = proTeamRosterService.findByPlayerIds(teamProPlayerIds);
        Set<String> setProPlayersInTeam = teamRosters.stream()
                .map(ProTeamRoster::getProPlayerId)
                .collect(Collectors.toSet());
        // Игроки команды, которые играли/играют в других командах
        Set<String> andOtherTeamPlayer = rosterForPlayers.stream()
                .filter(data -> !teamId.equalsIgnoreCase(data.getProTeamId()))
                .map(ProTeamRoster::getProPlayerId)
                .collect(Collectors.toSet());
        // Идентификаторы игроков для удаления!
        List<String> playerToDelete = setProPlayersInTeam.stream().filter(data -> !andOtherTeamPlayer.contains(data)).toList();
        teamRosters.stream().map(ProTeamRoster::getId).forEach(proTeamRosterService::remove);
        return playerToDelete;
    }
}
