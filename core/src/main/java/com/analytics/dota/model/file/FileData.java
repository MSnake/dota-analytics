package com.analytics.dota.model.file;

import com.analytics.dota.db.model.FileMetadata;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class FileData {
    @NotNull
    private FileMetadata fileMetadata;
    private byte[] data;
}
