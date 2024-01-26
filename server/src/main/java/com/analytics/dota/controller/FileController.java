package com.analytics.dota.controller;

import com.analytics.dota.mapper.FileMetadataModelMapper;
import com.analytics.dota.model.file.FileData;
import com.analytics.dota.model.response.FileMetadataResponseDto;
import com.analytics.dota.service.file.FileService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.CacheControl;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;

import static org.springframework.http.HttpHeaders.CACHE_CONTROL;
import static org.springframework.http.HttpHeaders.CONTENT_DISPOSITION;
import static org.springframework.http.HttpHeaders.CONTENT_LENGTH;
import static org.springframework.http.HttpHeaders.CONTENT_TYPE;

/**
 * Контроллер для работы с файлами
 */
@RestController
@RequiredArgsConstructor
@RequestMapping("/file")
@Tag(name = "File", description = "API для работы с файлами")
public class FileController {
    private final FileService service;
    private final FileMetadataModelMapper mapper;

    @PostMapping(value = "/upload", consumes = MediaType.MULTIPART_FORM_DATA_VALUE, produces = MediaType.APPLICATION_JSON_VALUE)
    @Operation(summary = "Загрузка файла")
    public FileMetadataResponseDto uploadFile(@Parameter(description = "файл", required = true) @RequestParam("file") MultipartFile file) throws IOException {
        return mapper.fileMetadataToFileMetadataResponseDto(service.upload(file.getOriginalFilename(), file.getSize(), file.getContentType(), file.getInputStream()));
    }

    @GetMapping(value = "/{id}")
    @Operation(summary = "Получение файла")
    public ResponseEntity<byte[]> getFile(@Parameter(description = "идентификатор файла", example = "5faff021-0f03-4667-9aea-e6d643705437", required = true) @PathVariable String id) {
        FileData fileData = service.getFileData(id);
        return ResponseEntity.status(HttpStatus.OK)
                .header(CONTENT_TYPE, fileData.getFileMetadata().getHttpContentType())
                .header(CACHE_CONTROL, CacheControl.noCache().getHeaderValue())
                .header(CONTENT_DISPOSITION, "attachment; filename=" + fileData.getFileMetadata().getName().replace(" ", "_"))
                .header(CONTENT_LENGTH, fileData.getFileMetadata().getSize().toString())
                .body(fileData.getData());
    }

    @GetMapping(value = "/{id}/view")
    @Operation(summary = "Получение файла на просмотр")
    public ResponseEntity<byte[]> getFileForView(@Parameter(description = "идентификатор файла", example = "5faff021-0f03-4667-9aea-e6d643705437", required = true) @PathVariable String id) {
        FileData fileData = service.getFileData(id);
        return ResponseEntity.status(HttpStatus.OK)
                .header(CONTENT_TYPE, fileData.getFileMetadata().getHttpContentType())
                .header(CACHE_CONTROL, CacheControl.noCache().getHeaderValue())
                .body(fileData.getData());
    }

    @DeleteMapping(value = "/{id}", produces = MediaType.APPLICATION_JSON_VALUE)
    @Operation(summary = "Удаление файла")
    public void removeById(@Parameter(description = "идентификатор файла", example = "5faff021-0f03-4667-9aea-e6d643705437", required = true) @PathVariable String id) {
        service.remove(id);
    }
}
