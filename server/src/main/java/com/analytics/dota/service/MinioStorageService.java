package com.analytics.dota.service;

import com.analytics.dota.config.minio.MinioConfiguration;
import io.minio.GetObjectArgs;
import io.minio.MinioClient;
import io.minio.PutObjectArgs;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.InputStream;

@Service
@RequiredArgsConstructor
@Slf4j
public class MinioStorageService {

    private final MinioClient minioClient;
    private final MinioConfiguration minioConfiguration;

    public void save(MultipartFile file, String fileUuid) throws Exception {
        minioClient.putObject(
                PutObjectArgs.builder()
                        .bucket(minioConfiguration.bucketName())
                        .object(fileUuid)
                        .stream(file.getInputStream(), file.getSize(), minioConfiguration.putObjectPartSize())
                        .build()
        );
    }

    public InputStream getInputStream(String fileUuid, long offset, long length) throws Exception {
        return minioClient.getObject(
                GetObjectArgs.builder()
                        .bucket(minioConfiguration.bucketName())
                        .offset(offset)
                        .length(length)
                        .object(fileUuid)
                        .build());
    }
}
