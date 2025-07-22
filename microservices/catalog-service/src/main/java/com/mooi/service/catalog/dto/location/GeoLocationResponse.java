package com.mooi.service.catalog.dto.location;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class GeoLocationResponse {
    private String ip;
    private String country;
    private String state;
    private String city;
    private String postal;
    private String isoCode;

    // Constructor
    public GeoLocationResponse(String ip, String country, String state, String city, String postal, String isoCode) {
        this.ip = ip;
        this.country = country;
        this.state = state;
        this.city = city;
        this.postal = postal;
        this.isoCode = isoCode;
    }

    // Getters y Setters (o usa Lombok: @Getter @Setter)
}
