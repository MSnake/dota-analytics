
package com.analytics.dota.service.scheduler;

import com.analytics.dota.service.processing.upload.ItemsProcessingService;
import lombok.extern.slf4j.Slf4j;
import net.javacrumbs.shedlock.spring.annotation.SchedulerLock;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;

/**
 * Сервис для планировщика по загрузке информации о предметах
 */
@Service
@Slf4j
@ConditionalOnProperty(value = "app.scheduler.enabler.uploadItems", havingValue = "true")
public class UploadItemsSchedulerService extends LockSchedulerService {

    private final ItemsProcessingService itemsProcessingService;

    public UploadItemsSchedulerService(ItemsProcessingService itemsProcessingService) {
        this.itemsProcessingService = itemsProcessingService;
    }

    /**
     * Импорт информации о предметах (каждый день в 12 ночи)
     */
    @Scheduled(cron = "${app.scheduler.cron.upload.items}")
    @SchedulerLock(name = "uploadItems")
    @Override
    public void run() {
        log.info("START UPLOAD ITEMS JOB");
        itemsProcessingService.execute();
        log.info("FINISH UPLOAD ITEMS JOB");
    }
}
