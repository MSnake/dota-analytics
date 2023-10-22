package com.analytics.dota;


import com.analytics.dota.config.minio.MinioConfiguration;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.properties.EnableConfigurationProperties;

@SpringBootApplication
@EnableConfigurationProperties(value = {MinioConfiguration.class})
public class DASpringBootApplication {

    /**
     * Стартовый метод приложения
     *
     * @param args список атрибутов
     */
    public static void main(String[] args) {
        SpringApplication.run(new Class<?>[]{DASpringBootApplication.class}, args);
    }
}
