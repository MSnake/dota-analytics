package com.analytics.dota.config.minio;

import org.springframework.boot.context.properties.ConfigurationProperties;

@ConfigurationProperties(prefix = "minio")
public record MinioConfiguration(Boolean enabled, String url, String username, String password, String bucketName, Long putObjectPartSize) {
}
