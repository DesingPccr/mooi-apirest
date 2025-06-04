package com.mooi.service.catalog.dto.auth;

import com.mooi.shared.enums.StatusEnum;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
public class PoliciesDto {
    private Long id;
    private String name;
    private String targetResource;
    private String conditionExpr;
    private String effect;
    private StatusEnum status;

    public PoliciesDto() {}

    public PoliciesDto(Long id, String name, String targetResource, String conditionExpr, String effect) {
        this.id = id;
        this.name = name;
        this.targetResource = targetResource;
        this.conditionExpr = conditionExpr;
        this.effect = effect;
//        this.status = status;
    }
}
