package com.analytics.dota;


import com.analytics.dota.config.minio.MinioConfiguration;
import com.analytics.dota.config.opendota.OpenDotaConfiguration;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.properties.EnableConfigurationProperties;

@SpringBootApplication
@EnableConfigurationProperties(value = {OpenDotaConfiguration.class, MinioConfiguration.class})
public class DataHandlerSpringBootApplication {

    /**
     * Стартовый метод приложения
     *
     * @param args список атрибутов
     */
    public static void main(String[] args) {
        SpringApplication.run(new Class<?>[]{DataHandlerSpringBootApplication.class}, args);
    }
}
