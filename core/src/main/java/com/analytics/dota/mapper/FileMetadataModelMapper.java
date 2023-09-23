package com.analytics.dota.mapper;

import com.analytics.dota.db.model.FileMetadata;
import com.analytics.dota.model.request.FileMetadataRequestDto;
import com.analytics.dota.model.response.FileMetadataResponseDto;
import org.mapstruct.Mapper;
import org.mapstruct.ReportingPolicy;

import java.time.LocalDateTime;
import java.time.LocalTime;

@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.IGNORE, imports = {LocalDateTime.class, LocalTime.class})
public interface FileMetadataModelMapper extends BaseMapper {

    FileMetadata fileMetadataRequestDtoToFileMetadata(FileMetadataRequestDto fileMetadataRequestDto);

    FileMetadataResponseDto fileMetadataToFileMetadataResponseDto(FileMetadata fileMetadata);
}
