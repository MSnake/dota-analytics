package com.analytics.dota.service.scheduler;

import com.analytics.dota.service.processing.upload.TeamPlayersProcessingService;
import lombok.extern.slf4j.Slf4j;
import net.javacrumbs.shedlock.spring.annotation.SchedulerLock;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;

/**
 * Сервис для планировщика по загрузке информации об игроках про команд
 */
@Service
@Slf4j
@ConditionalOnProperty(value = "app.scheduler.enabler.uploadTeamPlayers", havingValue = "true")
public class UploadTeamPlayersSchedulerService extends LockSchedulerService {

    private final TeamPlayersProcessingService teamPlayersProcessingService;

    public UploadTeamPlayersSchedulerService(TeamPlayersProcessingService teamPlayersProcessingService) {
        this.teamPlayersProcessingService = teamPlayersProcessingService;
    }

    /**
     * Импорт информации об игроках про команд (каждый день в час ночи)
     */
    @Scheduled(cron = "${app.scheduler.cron.upload.teamPlayers}")
    @SchedulerLock(name = "uploadTeamPlayers")
    @Override
    public void run() {
        log.info("START UPLOAD TEAM PLAYERS JOB");
        teamPlayersProcessingService.execute();
        log.info("FINISH UPLOAD TEAM PLAYERS JOB");
    }
}
