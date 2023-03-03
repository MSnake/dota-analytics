package com.analytics.dota.db;

import org.springframework.boot.autoconfigure.domain.EntityScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;

@Configuration
@EntityScan(basePackages = { "com.analytics.dota.db"})
@EnableJpaRepositories(basePackages = {"com.analytics.dota.db"})
public class JpaConfig {
}
