package com.mooi.service.business.dto.business;

import java.util.List;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class BusinessRequest {
    private Long ownerId;
    private String name;
    private String description;
    private String contactInfo;
    private String identityDocument;
    // private String subscriptionsType;
    private BusinessBranchesRequest branch;
    private List<BusinessPreferenciaRequest> preferencias;
}
