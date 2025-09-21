package com.mooi.service.experiences.util;

import jakarta.persistence.AttributeConverter;
import jakarta.persistence.Converter;

import java.sql.Time;
import java.time.LocalTime;

@Converter(autoApply = true)
public class TimeConverter implements AttributeConverter<LocalTime, Time> {

    @Override
    public Time convertToDatabaseColumn(LocalTime localTime) {
        return localTime != null ? Time.valueOf(localTime) : null;
    }

    @Override
    public LocalTime convertToEntityAttribute(Time dbData) {
        return dbData != null ? dbData.toLocalTime() : null;
    }
}
