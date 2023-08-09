package com.analytics.dota.service.scheduler;

import com.analytics.dota.service.processing.upload.TeamsProcessingService;
import lombok.extern.slf4j.Slf4j;
import net.javacrumbs.shedlock.spring.annotation.SchedulerLock;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;

/**
 * Сервис для планировщика по загрузке информации о командах
 */
@Service
@Slf4j
@ConditionalOnProperty(value = "app.scheduler.enabler.uploadTeams", havingValue = "true")
public class UploadTeamsSchedulerService extends LockSchedulerService {

    private final TeamsProcessingService teamsProcessingService;

    public UploadTeamsSchedulerService(TeamsProcessingService teamsProcessingService) {
        this.teamsProcessingService = teamsProcessingService;
    }

    /**
     * Импорт информации о командах (каждый день в 12:30 ночи)
     */
    @Scheduled(cron = "${app.scheduler.cron.upload.teams}")
    @SchedulerLock(name = "uploadTeams")
    @Override
    public void run() {
        log.info("START UPLOAD TEAMS JOB");
        teamsProcessingService.execute();
        log.info("FINISH UPLOAD TEAMS JOB");
    }
}
