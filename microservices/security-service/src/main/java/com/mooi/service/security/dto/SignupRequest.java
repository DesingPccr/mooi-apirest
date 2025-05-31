package com.mooi.service.security.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class SignupRequest {
    // Users
    private String username;
    private String email;
    private String password;
    private String role;
    // Profile
    private String fistName;
    private String lastName;
    private String profileImage;
    private String identityDocument;
    private String identityDocumentImage;
    private String foodie;
    private String phone;
    private String country;
    private String region;
    private String address;

    // getters and setters

//
//    public String getUsername() {
//        return username;
//    }
//
//    public void setUsername(String username) {
//        this.username = username;
//    }
//
//    public String getEmail() {
//        return email;
//    }
//
//    public void setEmail(String email) {
//        this.email = email;
//    }
//
//    public String getPassword() {
//        return password;
//    }
//
//    public void setPassword(String password) {
//        this.password = password;
//    }
//
//    public String getRole() {
//        return role;
//    }
//
//    public void setRole(String role) {
//        this.role = role;
//    }
//
//    public String getFistName() {
//        return fistName;
//    }
//
//    public void setFistName(String fistName) {
//        this.fistName = fistName;
//    }
//
//    public String getLastName() {
//        return lastName;
//    }
//
//    public void setLastName(String lastName) {
//        this.lastName = lastName;
//    }
//
//    public String getProfileImage() {
//        return profileImage;
//    }
//
//    public void setProfileImage(String profileImage) {
//        this.profileImage = profileImage;
//    }
//
//    public String getIdentityDocument() {
//        return identityDocument;
//    }
//
//    public void setIdentityDocument(String identityDocument) {
//        this.identityDocument = identityDocument;
//    }
//
//    public String getIdentityDocumentImage() {
//        return identityDocumentImage;
//    }
//
//    public void setIdentityDocumentImage(String identityDocumentImage) {
//        this.identityDocumentImage = identityDocumentImage;
//    }
//
//    public String getFoodie() {
//        return foodie;
//    }
//
//    public void setFoodie(String foodie) {
//        this.foodie = foodie;
//    }
//
//    public String getPhone() {
//        return phone;
//    }
//
//    public void setPhone(String phone) {
//        this.phone = phone;
//    }
//
//    public String getCountry() {
//        return country;
//    }
//
//    public void setCountry(String country) {
//        this.country = country;
//    }
//
//    public String getRegion() {
//        return region;
//    }
//
//    public void setRegion(String region) {
//        this.region = region;
//    }
//
//    public String getAddress() {
//        return address;
//    }
//
//    public void setAddress(String address) {
//        this.address = address;
//    }
}

