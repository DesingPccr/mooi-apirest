package com.mooi.service.business.dto.business;

import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.LocalTime;

@Getter
@Setter
public class BusinessBranchesRequest {
    private Long id;
    private String name;
    private String address;
    private String phone;
    private Long countryId;
    private Long regionId;
    private BigDecimal latitude;
    private BigDecimal longitude;
    private LocalTime openingTime;
    private LocalTime closingTime;
}
