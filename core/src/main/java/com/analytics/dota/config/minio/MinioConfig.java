package com.analytics.dota.config.minio;

import io.minio.BucketExistsArgs;
import io.minio.MakeBucketArgs;
import io.minio.MinioClient;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
@ConditionalOnProperty(prefix = "minio", name = "enabled", havingValue = "true")
public class MinioConfig {

    @Bean
    public MinioClient minioClient(MinioConfiguration minioConfiguration) throws Exception {
        MinioClient client = MinioClient.builder()
                .endpoint(minioConfiguration.url())
                .credentials(minioConfiguration.username(), minioConfiguration.password())
                .build();
        if (!client.bucketExists(BucketExistsArgs.builder().bucket(minioConfiguration.bucketName()).build())) {
            client.makeBucket(
                    MakeBucketArgs
                            .builder()
                            .bucket(minioConfiguration.bucketName())
                            .build()
            );
        }
        return client;
    }
}
