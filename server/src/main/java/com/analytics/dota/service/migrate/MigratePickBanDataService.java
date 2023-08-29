package com.analytics.dota.service.migrate;

import com.analytics.dota.db.model.ProTeamOfficialMatch;
import com.analytics.dota.db.model.ProTeamOfficialPickBan;
import com.analytics.dota.db.model.TeamHeroBan;
import com.analytics.dota.db.model.TeamHeroPick;
import com.analytics.dota.service.ProTeamOfficialMatchService;
import com.analytics.dota.service.ProTeamOfficialPickBanService;
import com.analytics.dota.service.TeamHeroBanService;
import com.analytics.dota.service.TeamHeroPickService;
import jakarta.validation.constraints.NotNull;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

@Slf4j
@RequiredArgsConstructor
@Service
public class MigratePickBanDataService {

    private static final Integer PAGE_SIZE = 100;

    private final ProTeamOfficialMatchService proTeamOfficialMatchService;
    private final TeamHeroBanService teamHeroBanService;
    private final TeamHeroPickService teamHeroPickService;
    private final ProTeamOfficialPickBanService newPickBanService;

    public void migrateData() {
        int page = 0;
        boolean hasNext = true;
        while (hasNext) {
            Page<ProTeamOfficialMatch> pageOffMatches = proTeamOfficialMatchService.getAllPageable(PAGE_SIZE, page++);
            hasNext = pageOffMatches.hasNext();
            pageOffMatches.get().forEach(data -> {
                migrateRadiantPicks(data);
                migrateDirePicks(data);
                migrateRadiantBans(data);
                migrateDireBans(data);
            });
        }
    }

    private void migrateRadiantPicks(@NotNull ProTeamOfficialMatch proMatchInfo) {
        if (StringUtils.hasText(proMatchInfo.getRadiantTeamId()) && StringUtils.hasText(proMatchInfo.getRadiantPicksId())) {
            String radiantTeamId = proMatchInfo.getRadiantTeamId();
            String radiantPicksId = proMatchInfo.getRadiantPicksId();
            TeamHeroPick teamHeroPick = teamHeroPickService.getById(radiantPicksId);
            migratePick(teamHeroPick, proMatchInfo.getId(), radiantTeamId);

        }
    }

    private void migrateDirePicks(@NotNull ProTeamOfficialMatch proMatchInfo) {
        if (StringUtils.hasText(proMatchInfo.getDireTeamId()) && StringUtils.hasText(proMatchInfo.getDirePicksId())) {
            String direTeamId = proMatchInfo.getDireTeamId();
            String direPicksId = proMatchInfo.getDirePicksId();
            TeamHeroPick teamHeroPick = teamHeroPickService.getById(direPicksId);
            migratePick(teamHeroPick, proMatchInfo.getId(), direTeamId);
        }
    }

    private void migrateRadiantBans(@NotNull ProTeamOfficialMatch proMatchInfo) {
        if (StringUtils.hasText(proMatchInfo.getRadiantTeamId()) && StringUtils.hasText(proMatchInfo.getRadiantBansId())) {
            String radiantTeamId = proMatchInfo.getRadiantTeamId();
            String radiantBansId = proMatchInfo.getRadiantBansId();
            TeamHeroBan teamHeroBan = teamHeroBanService.getById(radiantBansId);
            migrateBan(teamHeroBan, proMatchInfo.getId(), radiantTeamId);
        }
    }

    private void migrateDireBans(@NotNull ProTeamOfficialMatch proMatchInfo) {
        if (StringUtils.hasText(proMatchInfo.getDireTeamId()) && StringUtils.hasText(proMatchInfo.getDireBansId())) {
            String direTeamId = proMatchInfo.getDireTeamId();
            String direBansId = proMatchInfo.getDireBansId();
            TeamHeroBan teamHeroBan = teamHeroBanService.getById(direBansId);
            migrateBan(teamHeroBan, proMatchInfo.getId(), direTeamId);
        }
    }

    private void migratePick(@NotNull TeamHeroPick teamHeroPick, @NotNull String matchId, @NotNull String teamId) {
        String heroId = teamHeroPick.getFirstPickHeroId();
        savePickBan(matchId, teamId, true, 1, heroId);
        heroId = teamHeroPick.getSecondPickHeroId();
        savePickBan(matchId, teamId, true, 2, heroId);
        heroId = teamHeroPick.getThirdPickHeroId();
        savePickBan(matchId, teamId, true, 3, heroId);
        heroId = teamHeroPick.getFourthPickHeroId();
        savePickBan(matchId, teamId, true, 4, heroId);
        heroId = teamHeroPick.getFifthPickHeroId();
        savePickBan(matchId, teamId, true, 5, heroId);
    }

    private void migrateBan(@NotNull TeamHeroBan teamHeroBan, @NotNull String matchId, @NotNull String teamId) {
        String heroId = teamHeroBan.getFirstBanHeroId();
        savePickBan(matchId, teamId, false, 1, heroId);
        heroId = teamHeroBan.getSecondBanHeroId();
        savePickBan(matchId, teamId, false, 2, heroId);
        heroId = teamHeroBan.getThirdBanHeroId();
        savePickBan(matchId, teamId, false, 3, heroId);
        heroId = teamHeroBan.getFourthBanHeroId();
        savePickBan(matchId, teamId, false, 4, heroId);
        heroId = teamHeroBan.getFifthBanHeroId();
        savePickBan(matchId, teamId, false, 5, heroId);
        heroId = teamHeroBan.getSixthBanHeroId();
        savePickBan(matchId, teamId, false, 6, heroId);
        heroId = teamHeroBan.getSeventhBanHeroId();
        savePickBan(matchId, teamId, false, 7, heroId);
    }

    private void savePickBan(@NotNull String matchId, @NotNull String teamId, @NotNull Boolean isPick, @NotNull Integer order, String heroId) {
        if (!StringUtils.hasText(heroId)) {
            log.error("MigratePickBanDataService::savePickBan empty hero id in match {}, team {} with pick marker {}", matchId, teamId, isPick);
            log.error("MigratePickBanDataService::savePickBan new pick/ban entity not created!");
            return;
        }
        boolean canMigrate = newPickBanService.findTheSame(matchId, teamId, heroId).isEmpty();
        if (canMigrate) {
            newPickBanService.create(createPickBan(matchId, teamId, isPick, order, heroId));
        }
    }

    private ProTeamOfficialPickBan createPickBan(String matchId, String teamId, Boolean isPick, Integer order, String heroId) {
        ProTeamOfficialPickBan result = new ProTeamOfficialPickBan();
        result.setProTeamOfficialMatchId(matchId);
        result.setProTeamId(teamId);
        result.setIsPick(isPick);
        result.setOrder(order);
        result.setHeroId(heroId);
        return result;
    }
}