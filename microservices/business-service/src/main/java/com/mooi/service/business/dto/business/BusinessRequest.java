package com.mooi.service.business.dto.business;

import java.util.List;

import lombok.Getter;
import lombok.Setter;

import jakarta.validation.constraints.*;

@Getter
@Setter
public class BusinessRequest {
    private Long ownerId;
    @NotBlank
    @Size(max = 255)
    private String name;
    @Size(max = 1000)
    private String description;
    @Size(max = 255)
    private String contactInfo;
    @Size(max = 50)
    private String identityDocument;
    private Long categoryId;
    private Long giroComercialId;
    // private String subscriptionsType;
    private BusinessBranchesRequest branch;
    private List<BusinessPreferenciaRequest> preferencias;
}
