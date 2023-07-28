package com.analytics.dota.service.scheduler;

import com.analytics.dota.service.processing.upload.ProMatchesProcessingService;
import lombok.extern.slf4j.Slf4j;
import net.javacrumbs.shedlock.spring.annotation.SchedulerLock;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;

/**
 * Сервис для планировщика по загрузке информации о матчах про команд
 */
@Service
@Slf4j
@ConditionalOnProperty(value = "app.scheduler.enabler.uploadProMatches", havingValue = "true")
public class UploadProMatchesSchedulerService extends LockSchedulerService {

    private final ProMatchesProcessingService proMatchesProcessingService;

    public UploadProMatchesSchedulerService(ProMatchesProcessingService proMatchesProcessingService) {
        this.proMatchesProcessingService = proMatchesProcessingService;
    }

    /**
     * Импорт информации о матчах про команд (каждый день в два ночи)
     */
    @Scheduled(cron = "${app.scheduler.cron.upload.matches}")
    @SchedulerLock(name = "uploadProMatches")
    @Override
    public void run() {
        log.info("START UPLOAD PRO MATCHES JOB");
        proMatchesProcessingService.execute();
        log.info("FINISH UPLOAD PRO MATCHES JOB");
    }
}
