package com.mooi.service.catalog.mapper;


import com.mooi.service.catalog.dto.PaisPrivateDto;
import com.mooi.service.catalog.dto.PaisPublicDto;
import com.mooi.service.catalog.model.Pais;
import com.mooi.shared.constants.StatusConstants;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.stream.Collectors;

@Component
public class PaisMapper {

    public PaisPublicDto toPublicDto(Pais pais) {
        PaisPublicDto dto = new PaisPublicDto();
        dto.setId(pais.getId());
        dto.setNombre(pais.getNombre());
        dto.setLocale(pais.getLocale());
        dto.setDivisa(pais.getDivisa());
        dto.setPhoneCode(pais.getPhoneCode());
        return dto;
    }

    public List<PaisPublicDto> toPublicDtoList(List<Pais> paises) {
        return paises.stream().map(this::toPublicDto).collect(Collectors.toList());
    }

    public PaisPrivateDto toPrivateDto(Pais pais) {
        PaisPrivateDto dto = new PaisPrivateDto();
        dto.setId(pais.getId());
        dto.setNombre(pais.getNombre());
        dto.setLocale(pais.getLocale());
        dto.setDivisa(pais.getDivisa());
        dto.setPhoneCode(pais.getPhoneCode());
        return dto;
    }

    public List<PaisPrivateDto> toPrivateDtoList(List<Pais> paises) {
        return paises.stream().map(this::toPrivateDto).collect(Collectors.toList());
    }

    public Pais toEntity(PaisPrivateDto dto) {
        Pais pais = new Pais();
        pais.setNombre(dto.getNombre());
        pais.setLocale(dto.getLocale());
        pais.setAbreviatura(dto.getAbreviatura());
        pais.setDivisa(dto.getDivisa());
        pais.setDivisaSimbolo(dto.getDivisaSimbolo());
        pais.setPhoneCode(dto.getPhoneCode());
        pais.setNacionalidad(dto.getNacionalidad());
        pais.setLanzamiento(dto.getLanzamiento());
        return pais;
    }

    public void updateEntityFormDto(PaisPrivateDto dto, Pais entity) {
        if (dto.getNombre() != null) entity.setNombre(dto.getNombre());
        if (dto.getLocale() != null) entity.setLocale(dto.getLocale());
        if (dto.getAbreviatura() != null) entity.setAbreviatura(dto.getAbreviatura());
        if (dto.getDivisa() != null) entity.setDivisa(dto.getDivisa());
        if (dto.getDivisaSimbolo() != null) entity.setDivisaSimbolo(dto.getDivisaSimbolo());
        if (dto.getPhoneCode() != null) entity.setPhoneCode(dto.getPhoneCode());
        if (dto.getNacionalidad() != null) entity.setNacionalidad(dto.getNacionalidad());
        if (dto.getLanzamiento() != null) entity.setLanzamiento(dto.getLanzamiento());
        if (dto.getEstado() != null) entity.setEstado(dto.getEstado());
    }

    public void deletePais(PaisPrivateDto dto) {
        dto.setEstado(StatusConstants.DELETED);
    }
}
