package com.analytics.dota.service.scheduler;

import com.analytics.dota.service.processing.upload.HeroesProcessingService;
import lombok.extern.slf4j.Slf4j;
import net.javacrumbs.shedlock.spring.annotation.SchedulerLock;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;

/**
 * Сервис для планировщика по загрузке информации о героях
 */
@Service
@Slf4j
@ConditionalOnProperty(value = "app.scheduler.enabler.uploadHeroes", havingValue = "true")
public class UploadHeroesSchedulerService extends LockSchedulerService {

    private final HeroesProcessingService heroesProcessingService;

    public UploadHeroesSchedulerService(HeroesProcessingService heroesProcessingService) {
        this.heroesProcessingService = heroesProcessingService;
    }

    /**
     * Импорт информации о героях (каждый день в 12 ночи)
     */
    @Scheduled(cron = "${app.scheduler.cron.upload.heroes}")
    @SchedulerLock(name = "uploadHeroes")
    @Override
    public void run() {
        log.info("START UPLOAD HEROES JOB");
        heroesProcessingService.execute();
        log.info("FINISH UPLOAD HEROES JOB");
    }
}
