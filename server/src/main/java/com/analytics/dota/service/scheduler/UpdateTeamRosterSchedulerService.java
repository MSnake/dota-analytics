package com.analytics.dota.service.scheduler;

import com.analytics.dota.service.processing.upload.TeamRosterProcessingService;
import lombok.extern.slf4j.Slf4j;
import net.javacrumbs.shedlock.spring.annotation.SchedulerLock;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;

/**
 * Сервис для планировщика по обновлению данных о составках команд
 */
@Service
@Slf4j
@ConditionalOnProperty(value = "app.scheduler.enabler.updateRoster", havingValue = "true")
public class UpdateTeamRosterSchedulerService extends LockSchedulerService {

    private final TeamRosterProcessingService teamRosterProcessingService;

    public UpdateTeamRosterSchedulerService(TeamRosterProcessingService teamRosterProcessingService) {
        this.teamRosterProcessingService = teamRosterProcessingService;
    }

    /**
     * Обновление данных о составках команд (каждый день в 8 утра)
     */
    @Scheduled(cron = "${app.scheduler.cron.update.roster}")
    @SchedulerLock(name = "updateTeamRoster")
    @Override
    public void run() {
        log.info("START UPDATE TEAM ROSTER JOB");
        teamRosterProcessingService.execute();
        log.info("FINISH UPDATE TEAM ROSTER JOB");
    }
}
