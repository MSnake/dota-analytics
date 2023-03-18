package com.analytics.dota.service.processing;

import com.analytics.dota.model.ProcessingDataType;
import com.analytics.dota.service.processing.OpenDotaDataProcessing;
import com.analytics.dota.utils.AnalyticsDotaException;
import jakarta.validation.constraints.NotNull;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
@RequiredArgsConstructor
public class OpenDotaDataProcessingManager {

    private final List<OpenDotaDataProcessing> openDotaDataProcessingServices;

    public OpenDotaDataProcessing getOpenDotaDataProcessing(@NotNull ProcessingDataType type) {
        return openDotaDataProcessingServices.stream()
                .filter(data -> data.getType() == type)
                .findAny()
                .orElseThrow(() -> new AnalyticsDotaException("Unsupported open dota data processing with type " + type));
    }
}
