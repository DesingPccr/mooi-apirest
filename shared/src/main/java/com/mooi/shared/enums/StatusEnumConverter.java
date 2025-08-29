//package com.mooi.shared.enums;
//
//import jakarta.persistence.AttributeConverter;
//import jakarta.persistence.Converter;
//
//@Converter(autoApply = false)
//public class StatusEnumConverter implements AttributeConverter<StatusEnum, String> {
//
//    @Override
//    public String convertToDatabaseColumn(StatusEnum attribute) {
//        return attribute == null ? null : attribute.name();
//    }
//
//    @Override
//    public StatusEnum convertToEntityAttribute(String dbData) {
//        return dbData == null ? null : StatusEnum.valueOf(dbData);
//    }
//}
//
////import jakarta.persistence.AttributeConverter;
////import jakarta.persistence.Converter;
////
////@Converter(autoApply = true)
////public class StatusEnumConverter implements AttributeConverter<StatusEnum, String> {
////
////    @Override
////    public String convertToDatabaseColumn(StatusEnum attribute) {
////        return attribute != null ? attribute.name() : null;
////    }
////
////    @Override
////    public StatusEnum convertToEntityAttribute(String dbData) {
////        return dbData != null ? StatusEnum.valueOf(dbData) : null;
////    }
////}