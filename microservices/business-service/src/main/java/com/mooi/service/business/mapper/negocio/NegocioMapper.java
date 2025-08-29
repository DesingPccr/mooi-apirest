package com.mooi.service.business.mapper.negocio;

import com.mooi.service.business.dto.business.NegocioDto;
import com.mooi.service.business.model.business.Businesses;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.stream.Collectors;

@Component
public class NegocioMapper {

    public NegocioDto toPrivateDto(Businesses businesses) {
        NegocioDto dto = new NegocioDto();
        dto.setId(businesses.getId());
        dto.setName(businesses.getName());
        dto.setDescription(businesses.getDescription());
        dto.setStatus(businesses.getStatus());
        dto.setGuid(businesses.getGuid());
        return dto;
    }

    public List<NegocioDto> toPrivateDtoList(List<Businesses> businessesList) {
        return businessesList.stream()
                .map(this::toPrivateDto)
                .collect(Collectors.toList());
//                .toList();
    }
}
