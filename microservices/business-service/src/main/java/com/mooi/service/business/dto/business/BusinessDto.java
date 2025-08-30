package com.mooi.service.business.dto.business;

import lombok.Getter;
import lombok.Setter;

import java.time.OffsetDateTime;
import java.util.UUID;

@Getter
@Setter
public class BusinessDto {
    private Long id;
    private Long ownerId;
    private String name;
    private String description;
    private String contactInfo;
    private String identityDocument;
    private String category;
    private String categoryDescription;
    private Boolean hasAppDelivery;
    private String paymentMethods;
    private Boolean acceptsReservations;
    private String ageRange;
    private String targetPopulation;
    private String lowClientDays;
    private String cuisineType;
    private String averageTicket;
    private String amenities;
    private String alcoholType;
    private String customerType;
    private String eventTypes;
    private String ambianceType;
    private String promotions;
    private String subscriptionType;
    private String status;
    private OffsetDateTime createdAt;
    private UUID guid;
    private Long branchesCount;
}
