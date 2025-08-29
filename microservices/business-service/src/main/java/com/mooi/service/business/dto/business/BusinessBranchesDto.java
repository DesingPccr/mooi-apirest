package com.mooi.service.business.dto.business;

import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.LocalTime;
import java.time.OffsetDateTime;
import java.util.UUID;

@Getter
@Setter
public class BusinessBranchesDto {
    private Long id;
    private Long businessId;
    private String name;
    private String address;
    private String phone;
    private Long countryId;
    private Long regionId;
    private BigDecimal latitude;
    private BigDecimal longitude;
    private LocalTime openingTime;
    private LocalTime closingTime;
    private String status;
    private OffsetDateTime createdAt;
    private UUID guid;
}
