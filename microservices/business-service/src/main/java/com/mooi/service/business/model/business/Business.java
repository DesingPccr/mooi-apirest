package com.mooi.service.business.model.business;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.OffsetDateTime;
import java.util.UUID;
import java.util.List;

@Getter
@Setter
@Entity
@Table(name = "businesses", schema = "business")
public class Business {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;

    @Column(name = "owner_id", nullable = false)
    private Long ownerId;

    @Column(name = "name", nullable = false)
    private String name;

    @Column(name = "description")
    private String description;

    @Column(name = "contact_info")
    private String contactInfo;

    @Column(name = "identity_document", nullable = false, unique = true)
    private String identityDocument;

    @Column(name = "category_id")
    private Long categoryId;

    @Column(name = "giro_comercial_id")
    private Long giroComercialId;

    // @Column(name = "category_description")
    // private String categoryDescription;

    // @Column(name = "has_app_delivery")
    // private Boolean hasAppDelivery;

    // @Column(name = "payment_methods")
    // private String paymentMethods;

    // @Column(name = "accepts_reservations")
    // private Boolean acceptsReservations;

    // @Column(name = "age_range")
    // private String ageRange;

    // @Column(name = "target_population")
    // private String targetPopulation;

    // @Column(name = "low_client_days")
    // private String lowClientDays;

    // @Column(name = "cuisine_type")
    // private String cuisineType;

    // @Column(name = "average_ticket")
    // private String averageTicket;

    // @Column(name = "amenities")
    // private String amenities;

    // @Column(name = "alcohol_type")
    // private String alcoholType;

    // @Column(name = "customer_type")
    // private String customerType;

    // @Column(name = "event_types")
    // private String eventTypes;

    // @Column(name = "ambiance_type")
    // private String ambianceType;

    // @Column(name = "promotions")
    // private String promotions;

    @Column(name = "subscription_type", columnDefinition = "text default 'Freemium'")
    private String subscriptionType;

    @Column(name = "status", nullable = false, updatable = false, insertable = false)
    private String status;

    @Column(name = "guid", nullable = false, updatable = false, insertable = false)
    private UUID guid;

    @Column(name = "created_at", nullable = false, updatable = false, insertable = false)
    private OffsetDateTime createdAt;

    @Column(name = "updated_at", nullable = false, updatable = false, insertable = false)
    private OffsetDateTime updatedAt;

    @OneToMany(mappedBy = "business", fetch = FetchType.LAZY, cascade = CascadeType.ALL)
    private List<BusinessImages> images;
}
