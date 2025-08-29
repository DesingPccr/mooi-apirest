package com.mooi.service.business.dto.business;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class BusinessRequest {
    private Long ownerId;
    private String name;
    private String description;
    private String contactInfo;
    private String identityDocumento;
    private String category;
    private String categoryDescription;
    private boolean hasAppDelivery;
    private String paymentMethod;
    private boolean acceptsReservations;
    private String ageRange;
    private String targetPopulation;
    private String lowClientDays;
    private String cuisineType;
    private String averageTicket;
    private String amenities;
    private String alcoholType;
    private String customerType;
    private String eventType;
    private String ambianceType;
    private String promotions;
    private String subscriptionsType;
}
