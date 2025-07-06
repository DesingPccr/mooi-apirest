package com.mooi.service.catalog.dto.location;

import com.mooi.shared.enums.StatusEnum;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

import java.util.UUID;

@Getter
@Setter
@AllArgsConstructor
public class CountryDto {
    private Long id;
    private String name;
    private String localeName;
    private String abbreviation;
    private String currency;
    private String currencySymbol;
    private String phoneCode;
    private String nationality;
    private Boolean launchStatus;
    private String status;
    private UUID guid; // Assuming guid is a String representation of UUID

  public CountryDto() {}

//    public CountryDto(Long id, String name, String code, String localeName, String abbreviation,
//                    String currency, String currencySymbol, String phoneCode, String nationality, String launchStatus, StatusEnum status){
//        this.id = id;
//        this.name = name;
//        this.code = code;
//        this.localeName = localeName;
//        this.abbreviation = abbreviation;
//        this.currency = currency;
//        this.currencySymbol = currencySymbol;
//        this.phoneCode = phoneCode;
//        this.nationality = nationality;
//        this.launchStatus = launchStatus;
//        this.status = status;
//    }
}
