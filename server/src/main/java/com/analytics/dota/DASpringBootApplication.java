package com.analytics.dota;


import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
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
