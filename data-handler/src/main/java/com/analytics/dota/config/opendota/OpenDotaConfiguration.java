package com.analytics.dota.config.opendota;

import org.springframework.boot.context.properties.ConfigurationProperties;

@ConfigurationProperties("opendota")
public record OpenDotaConfiguration(String url, String apiKey) {
}
