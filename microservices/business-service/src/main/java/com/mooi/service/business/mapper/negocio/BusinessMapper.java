package com.mooi.service.business.mapper.negocio;

import com.mooi.service.business.dto.business.BusinessDto;
import com.mooi.service.business.dto.business.BusinessRequest;
import com.mooi.service.business.model.business.Business;

import org.springframework.stereotype.Component;

import java.util.List;
import java.util.stream.Collectors;

@Component
public class BusinessMapper {

    public BusinessDto toDto(Business entity) {
        BusinessDto dto = new BusinessDto();
        dto.setId(entity.getId());
        dto.setOwnerId(entity.getOwnerId());
        dto.setName(entity.getName());
        dto.setDescription(entity.getDescription());
        dto.setContactInfo(entity.getContactInfo());
        dto.setIdentityDocument(entity.getIdentityDocument());
        // dto.setCategory(entity.getCategory());
        // dto.setCategoryDescription(entity.getCategoryDescription());
        // dto.setHasAppDelivery(entity.getHasAppDelivery());
        // dto.setPaymentMethods(entity.getPaymentMethods());
        // dto.setAcceptsReservations(entity.getAcceptsReservations());
        // dto.setAgeRange(entity.getAgeRange());
        // dto.setTargetPopulation(entity.getTargetPopulation());
        // dto.setLowClientDays(entity.getLowClientDays());
        // dto.setCuisineType(entity.getCuisineType());
        // dto.setAverageTicket(entity.getAverageTicket());
        // dto.setAmenities(entity.getAmenities());
        // dto.setAlcoholType(entity.getAlcoholType());
        // dto.setCustomerType(entity.getCustomerType());
        // dto.setEventTypes(entity.getEventTypes());
        // dto.setAmbianceType(entity.getAmbianceType());
        // dto.setPromotions(entity.getPromotions());
        dto.setSubscriptionType(entity.getSubscriptionType());
        dto.setStatus(entity.getStatus());
        dto.setCreatedAt(entity.getCreatedAt());
        dto.setGuid(entity.getGuid());
        return dto;
    }

    public Business toEntity(BusinessRequest request) {
        Business entity = new Business();
        entity.setOwnerId(request.getOwnerId());
        entity.setName(request.getName());
        entity.setDescription(request.getDescription());
        entity.setContactInfo(request.getContactInfo());
        entity.setCategoryId(request.getCategoryId());
        entity.setGiroComercialId(request.getGiroComercialId());
        entity.setIdentityDocument(request.getIdentityDocument());
        // entity.setCategory(request.getCategory());
        // entity.setCategoryDescription(request.getCategoryDescription());
        // entity.setHasAppDelivery(request.isHasAppDelivery());
        // entity.setPaymentMethods(request.getPaymentMethod());
        // entity.setAcceptsReservations(request.isAcceptsReservations());
        // entity.setAgeRange(request.getAgeRange());
        // entity.setTargetPopulation(request.getTargetPopulation());
        // entity.setLowClientDays(request.getLowClientDays());
        // entity.setCuisineType(request.getCuisineType());
        // entity.setAverageTicket(request.getAverageTicket());
        // entity.setAmenities(request.getAmenities());
        // entity.setAlcoholType(request.getAlcoholType());
        // entity.setCustomerType(request.getCustomerType());
        // entity.setEventTypes(request.getEventType());
        // entity.setAmbianceType(request.getAmbianceType());
        // entity.setPromotions(request.getPromotions());
        // entity.setSubscriptionType(request.getSubscriptionsType());
        return entity;
    }

    public List<BusinessDto> toDtoList(List<Business> entities) {
        return entities.stream().map(this::toDto).collect(Collectors.toList());
    }
}
