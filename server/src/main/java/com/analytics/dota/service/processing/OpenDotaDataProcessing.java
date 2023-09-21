package com.analytics.dota.service.processing;

import com.analytics.dota.mapper.BaseMapper;
import com.analytics.dota.model.ProcessingDataType;
import com.analytics.dota.service.opendota.OpenDotaClientService;
import com.analytics.dota.service.opendota.OpenDotaMapperHelper;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@RequiredArgsConstructor
public abstract class OpenDotaDataProcessing {

    protected final OpenDotaClientService openDotaClientService;
    protected final OpenDotaMapperHelper openDotaMapperHelper;

    public abstract ProcessingDataType getType();

    public abstract void execute();
}
