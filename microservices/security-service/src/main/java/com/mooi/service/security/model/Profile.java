package com.mooi.service.security.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.util.UUID;

@Getter
@Setter
@Entity
@Table(name = "profiles", schema = "auth")
public class Profile {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(nullable = false, updatable = false)
    private UUID id;

    @Column(name = "first_name")
    private String firstName;

    @Column(name = "last_name")
    private String lastName;

    @Column(name = "profile_image")
    private String profileImage;

    @Column(name = "identity_document")
    private String identityDocument;

    @Column(name = "identity_document_image")
    private String identityDocumentImage;

    private String fodiee;

    private String phone;

    @Column(name = "country_name")
    private String countryName;

    @Column(name = "region_id")
    private Long regionId;

    private String address;
}

//@Entity
//@Table(name = "profiles", schema = "auth")
//public class Profile {
//    @Id
//    @GeneratedValue(strategy = GenerationType.UUID)
//    @Column(name = "id", updatable = false, nullable = false)
//    private UUID id;
//
//    @Column(name = "first_name")
//    private String firstName;
//
//    @Column(name = "last_name")
//    private String lastName;
//
//    @Column(name = "profile_image")
//    private String profileImage;
//
//    @Column(name = "identity_document")
//    private String identityDocument;
//
//    @Column(name = "identity_document_image")
//    private String identityDocumentImage;
//
//    @Column(name = "fodiee")
//    private String fodiee;
//
//    @Column(name = "phone")
//    private String phone;
//
//    @Column(name = "country_name")
//    private String countryName;
//
//    @Column(name = "region_id")
//    private Long regionId;
//
//    @Column(name = "address")
//    private String address;
//}
