package com.analytics.dota.controller;

import com.analytics.dota.db.model.FileMetadata;
import com.analytics.dota.mapper.FileMetadataModelMapper;
import com.analytics.dota.model.request.FileMetadataRequestDto;
import com.analytics.dota.model.response.FileMetadataResponseDto;
import com.analytics.dota.service.FileMetadataService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * Контроллер для работы с мета-информацией файлов
 */
@RestController
@RequiredArgsConstructor
@RequestMapping("/file/metadata/")
@Tag(name = "FileMetadata", description = "API для работы с мета-информацией файлов")
public class FileMetadataController {
    private final FileMetadataService service;
    private final FileMetadataModelMapper mapper;

    @PostMapping(value = "/create", consumes = MediaType.APPLICATION_JSON_VALUE, produces = MediaType.APPLICATION_JSON_VALUE)
    @Operation(summary = "Создание мета-информации файла")
    public FileMetadataResponseDto create(@Parameter(description = "мета-информация файла", required = true) @RequestBody FileMetadataRequestDto data) {
        FileMetadata createData = mapper.fileMetadataRequestDtoToFileMetadata(data);
        return mapper.fileMetadataToFileMetadataResponseDto(service.create(createData));
    }

    @PostMapping(value = "/{id}/update", consumes = MediaType.APPLICATION_JSON_VALUE, produces = MediaType.APPLICATION_JSON_VALUE)
    @Operation(summary = "Обновление мета-информации файла")
    public FileMetadataResponseDto create(@Parameter(description = "идентификатор мета-информации файла", example = "5faff021-0f03-4667-9aea-e6d643705437", required = true) @PathVariable String id,
                                          @Parameter(description = "обновленная мета-информация файла", required = true) @RequestBody FileMetadataRequestDto data) {
        FileMetadata toUpdate = mapper.fileMetadataRequestDtoToFileMetadata(data);
        toUpdate.setId(id);
        return mapper.fileMetadataToFileMetadataResponseDto(service.update(toUpdate));
    }

    @GetMapping(value = "/{id}", produces = MediaType.APPLICATION_JSON_VALUE)
    @Operation(summary = "Получение мета-информации файла")
    public FileMetadataResponseDto findById(@Parameter(description = "идентификатор мета-информации файла", example = "5faff021-0f03-4667-9aea-e6d643705437", required = true) @PathVariable String id) {
        return mapper.fileMetadataToFileMetadataResponseDto(service.findById(id));
    }
}
