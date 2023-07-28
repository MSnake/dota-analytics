package com.analytics.dota.service.scheduler;

import com.analytics.dota.service.processing.upload.TeamPlayerOfficialMatchProcessingService;
import lombok.extern.slf4j.Slf4j;
import net.javacrumbs.shedlock.spring.annotation.SchedulerLock;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;

/**
 * Сервис для планировщика по загрузке информации о матчах про игроков в рамках про игр
 */
@Service
@Slf4j
@ConditionalOnProperty(value = "app.scheduler.enabler.uploadTeamPlayersOfficialMatch", havingValue = "true")
public class UploadTeamPlayersOfficialMatchSchedulerService extends LockSchedulerService {

    private final TeamPlayerOfficialMatchProcessingService teamPlayerOfficialMatchProcessingService;

    public UploadTeamPlayersOfficialMatchSchedulerService(TeamPlayerOfficialMatchProcessingService teamPlayerOfficialMatchProcessingService) {
        this.teamPlayerOfficialMatchProcessingService = teamPlayerOfficialMatchProcessingService;
    }

    /**
     * Импорт информации о матчах про игроков в рамках про игр(каждый день в 9 утра)
     */
    @Scheduled(cron = "${app.scheduler.cron.upload.teamPlayersOfficialMatch}")
    @SchedulerLock(name = "uploadTeamPlayersOfficialMatch")
    @Override
    public void run() {
        log.info("START UPLOAD TEAM PLAYERS OFFICIAL MATCHES JOB");
        teamPlayerOfficialMatchProcessingService.execute();
        log.info("FINISH UPLOAD TEAM PLAYERS OFFICIAL MATCHES JOB");
    }
}
