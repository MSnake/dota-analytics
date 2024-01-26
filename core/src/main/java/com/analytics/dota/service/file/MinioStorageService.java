package com.analytics.dota.service.file;

import com.analytics.dota.config.minio.MinioConfiguration;
import com.analytics.dota.db.model.FileMetadata;
import io.minio.GetObjectArgs;
import io.minio.GetObjectResponse;
import io.minio.MinioClient;
import io.minio.PutObjectArgs;
import io.minio.RemoveObjectArgs;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.io.InputStream;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

@Service
@RequiredArgsConstructor
@Slf4j
public class MinioStorageService {

    private final MinioClient minioClient;
    private final MinioConfiguration minioConfiguration;

    public String save(@NotBlank String fileName, @NotNull Long fileSize, @NotBlank String httpContentType, InputStream fileData) throws Exception {
        Map<String, String> userMetadata = new HashMap<>();
        userMetadata.put("fileName", fileName);
        userMetadata.put("contentType", httpContentType);
        String fileId = UUID.randomUUID().toString();
        minioClient.putObject(
                PutObjectArgs.builder()
                        .bucket(minioConfiguration.bucketName())
                        .object(fileId)
                        .contentType(httpContentType)
                        .userMetadata(userMetadata)
                        .stream(fileData, fileSize, minioConfiguration.putObjectPartSize())
                        .build()
        );
        return fileId;
    }

    public void save(@NotNull FileMetadata metadata, InputStream fileData) throws Exception {
        Map<String, String> userMetadata = new HashMap<>();
        userMetadata.put("fileName", metadata.getName());
        userMetadata.put("contentType", metadata.getHttpContentType());
        minioClient.putObject(
                PutObjectArgs.builder()
                        .bucket(minioConfiguration.bucketName())
                        .object(metadata.getId())
                        .contentType(metadata.getHttpContentType())
                        .userMetadata(userMetadata)
                        .stream(fileData, metadata.getSize(), minioConfiguration.putObjectPartSize())
                        .build()
        );
    }

    public GetObjectResponse getFileObjectResponse(String fileUuid) throws Exception {
        return minioClient.getObject(
                GetObjectArgs.builder()
                        .bucket(minioConfiguration.bucketName())
                        .object(fileUuid)
                        .build());
    }

    public InputStream getFileInputStream(String fileUuid) throws Exception {
        return minioClient.getObject(
                GetObjectArgs.builder()
                        .bucket(minioConfiguration.bucketName())
                        .object(fileUuid)
                        .build());
    }

    public void remove(String fileUuid) throws Exception {
        minioClient.removeObject(
                RemoveObjectArgs.builder()
                        .bucket(minioConfiguration.bucketName())
                        .object(fileUuid)
                        .build());
    }
}
