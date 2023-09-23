package com.analytics.dota.service.file;

import com.analytics.dota.config.minio.MinioConfiguration;
import io.minio.GetObjectArgs;
import io.minio.GetObjectResponse;
import io.minio.MinioClient;
import io.minio.PutObjectArgs;
import io.minio.RemoveObjectArgs;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.InputStream;
import java.util.HashMap;
import java.util.Map;

@Service
@RequiredArgsConstructor
@Slf4j
public class MinioStorageService {

    private final MinioClient minioClient;
    private final MinioConfiguration minioConfiguration;

    public void save(MultipartFile file, String fileUuid) throws Exception {
        Map<String, String> userMetadata = new HashMap<>();
        userMetadata.put("fileName", file.getOriginalFilename());
        userMetadata.put("contentType", file.getContentType());
        minioClient.putObject(
                PutObjectArgs.builder()
                        .bucket(minioConfiguration.bucketName())
                        .object(fileUuid)
                        .contentType(file.getContentType())
                        .userMetadata(userMetadata)
                        .stream(file.getInputStream(), file.getSize(), minioConfiguration.putObjectPartSize())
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
