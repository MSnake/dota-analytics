package com.analytics.dota.service.scheduler;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.scheduling.annotation.Async;

/**
 * Абстрактный класс для блокирующих планировщиков
 *
 */
@Slf4j
@RequiredArgsConstructor
public abstract class LockSchedulerService {

    /**
     * Запуск планировщика
     */
    @Async("schedulerThreadPoolTaskExecutor")
    public abstract void run();
}
