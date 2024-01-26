package com.analytics.dota.service.file;

import com.analytics.dota.db.model.FileMetadata;
import com.analytics.dota.model.file.FileData;
import com.analytics.dota.service.FileMetadataService;
import com.analytics.dota.utils.AnalyticsDotaException;
import io.minio.GetObjectResponse;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.io.InputStream;

@Service
@RequiredArgsConstructor
@Slf4j
public class FileService {

    private final FileMetadataService fileMetadataService;
    private final MinioStorageService minioStorageService;

    @Transactional
    public FileMetadata upload(@NotBlank String fileName, @NotNull Long fileSize, @NotBlank String httpContentType, InputStream fileData) {
        try {
            FileMetadata metadata = FileMetadata.builder()
                    .name(fileName)
                    .size(fileSize)
                    .httpContentType(httpContentType)
                    .build();
            FileMetadata fileMetadata = fileMetadataService.create(metadata);
            minioStorageService.save(metadata, fileData);
            return fileMetadata;
        } catch (Exception ex) {
            log.error("Exception occurred when trying to save the file", ex);
            throw new AnalyticsDotaException("Exception occurred when trying to save the file", ex);
        }
    }

    public FileData getFileData(@NotNull String fileId) {
        FileMetadata metaData = fileMetadataService.getById(fileId);
        byte[] fileBytes = getFileBytes(fileId);
        return FileData.builder()
                .fileMetadata(metaData)
                .data(fileBytes)
                .build();
    }

    @Transactional
    public void remove(@NotNull String fileId) {
        try {
            fileMetadataService.remove(fileId);
            minioStorageService.remove(fileId);
        } catch (Exception ex) {
            log.error("Exception occurred when trying to remove the file with id " + fileId, ex);
            throw new AnalyticsDotaException("Exception occurred when trying to remove the file with id " + fileId, ex);
        }
    }

    public byte[] getFileBytes(@NotNull String fileId) {
        try (GetObjectResponse fileObjectResponse = minioStorageService.getFileObjectResponse(fileId)) {
            return fileObjectResponse.readAllBytes();
        } catch (Exception ex) {
            log.error("Exception occurred when trying to read file with id {}", fileId);
            throw new AnalyticsDotaException("Exception occurred when trying to read file with id " + fileId, ex);
        }
    }
}
