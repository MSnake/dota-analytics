package com.analytics.dota.db;

import org.springframework.boot.autoconfigure.domain.EntityScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;
import org.springframework.transaction.annotation.EnableTransactionManagement;

@Configuration
@EntityScan(basePackages = {"com.analytics.dota.db"})
@EnableJpaRepositories(basePackages = {"com.analytics.dota.db"})
@EnableTransactionManagement
public class JpaConfig {
}
