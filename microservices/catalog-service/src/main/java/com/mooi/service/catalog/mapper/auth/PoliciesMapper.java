package com.mooi.service.catalog.mapper.auth;

import com.mooi.service.catalog.dto.auth.PoliciesDto;
import com.mooi.service.catalog.model.auth.Policies;
import com.mooi.shared.constants.StatusConstants;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.stream.Collectors;

@Component
public class PoliciesMapper {
    public PoliciesDto toPrivateDto(Policies policies) {
        PoliciesDto dto = new PoliciesDto();
        dto.setId(policies.getId());
        dto.setName(policies.getName());
        dto.setTargetResource(policies.getTargetResource());
        dto.setConditionExpr(policies.getConditionExpr());
        dto.setEffect(policies.getEffect());
        dto.setStatus(policies.getStatus());
        return dto;
    }

    public List<PoliciesDto> toPrivateDtoList(List<Policies> policies) {
        return policies.stream().map(this::toPrivateDto).collect(Collectors.toList());
    }

    public Policies toEntity(PoliciesDto dto) {
        Policies policies = new Policies();
        policies.setName(dto.getName());
        policies.setTargetResource(dto.getTargetResource());
        policies.setConditionExpr(dto.getConditionExpr());
        policies.setEffect(dto.getEffect());
        policies.setStatus(dto.getStatus() != null ? dto.getStatus() : StatusConstants.ACTIVE);
        return policies;
    }

    public void updateEntityFromDto(PoliciesDto dto, Policies entity) {
        if (dto.getName() != null) entity.setName(dto.getName());
        if (dto.getTargetResource() != null) entity.setTargetResource(dto.getTargetResource());
        if (dto.getConditionExpr() != null) entity.setConditionExpr(dto.getConditionExpr());
        if (dto.getEffect() != null) entity.setEffect(dto.getEffect());
        if(dto.getStatus() != null) entity.setStatus(dto.getStatus());
    }

    public void deleteEntity(PoliciesDto dto) {
        dto.setStatus(StatusConstants.DELETED);
    }
}
