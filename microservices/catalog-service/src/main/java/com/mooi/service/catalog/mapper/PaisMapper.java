package com.mooi.service.catalog.mapper;


import com.mooi.service.catalog.dto.PaisDto;
import com.mooi.service.catalog.model.Pais;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.stream.Collectors;

@Component
public class PaisMapper {

    public PaisDto toDto(Pais pais) {
        PaisDto dto = new PaisDto();
        dto.setId(pais.getId());
        dto.setNombre(pais.getNombre());
        dto.setLocale(pais.getLocale());
        dto.setDivisa(pais.getDivisa());
        dto.setPhoneCode(pais.getPhoneCode());
        return dto;
    }

    public List<PaisDto> toDtoList(List<Pais> paises) {
        return paises.stream().map(this::toDto).collect(Collectors.toList());
    }
}
