package com.analytics.dota.mapper;

import org.mapstruct.Named;

import java.time.Instant;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.ZoneOffset;

public interface BaseMapper {

    @Named("longToLocalTime")
    default LocalTime longToLocalTime(Long duration) {
        return LocalTime.ofSecondOfDay(duration);
    }

    @Named("instantToLocalDateTime")
    default LocalDateTime instantToLocalDateTime(Instant instant) {
        return LocalDateTime.ofInstant(instant, ZoneOffset.UTC);
    }

    @Named("localDateTimeToInstant")
    default Instant localDateTimeToInstant(LocalDateTime localDateTime) {
        return localDateTime.toInstant(ZoneOffset.UTC);
    }
}
