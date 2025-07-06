package com.mooi.service.catalog.dto.location;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
public class CountryRequest {
    private String localeName;
    private String abbreviation;
    private String currency;
    private String currencySymbol;
    private String phoneCode;
    private String nationality;
    private Boolean launchStatus;
    private String status;

    public CountryRequest() {}
}
