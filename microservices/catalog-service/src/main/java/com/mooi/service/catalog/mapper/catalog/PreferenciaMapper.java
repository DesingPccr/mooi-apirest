package com.mooi.service.catalog.mapper.catalog;

import com.mooi.service.catalog.dto.catalog.PreferenciaDto;
import com.mooi.service.catalog.model.catalog.Preferencia;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class PreferenciaMapper {
    public PreferenciaDto toPrivateDto(Preferencia preferencia) {
        PreferenciaDto dto = new PreferenciaDto();
        dto.setId(preferencia.getId());
        dto.setMaestro(preferencia.getMaestro());
//        dto.setMaestroId(preferencia.getMaestro().getId());
//        dto.setMaestroName(preferencia.getMaestro().getName());
        dto.setQuestion(preferencia.getQuestion());
        dto.setProfileStatus(preferencia.getProfileStatus());
        dto.setMultipleSelection(preferencia.getMultipleSelection());
        dto.setStatus(preferencia.getStatus());
        dto.setGuid(preferencia.getGuid());
        return dto;
    }

    public List<PreferenciaDto> toPrivateDtoList(List<Preferencia> preferencias) {
        return preferencias.stream().map(this::toPrivateDto).toList();
    }

    public Preferencia toEntity(PreferenciaDto dto) {
        Preferencia preferencia = new Preferencia();
        preferencia.setMaestro(dto.getMaestro());
        preferencia.setQuestion(dto.getQuestion());
        preferencia.setProfileStatus(dto.getProfileStatus());
        preferencia.setMultipleSelection(dto.getMultipleSelection());
        preferencia.setStatus(dto.getStatus());
        return preferencia;
    }

    public void updateEntityFromDto(PreferenciaDto dto, Preferencia entity) {
        if (dto.getQuestion() != null) entity.setQuestion(dto.getQuestion());
        if (dto.getProfileStatus() != null) entity.setProfileStatus(dto.getProfileStatus());
        if (dto.getMultipleSelection() != null) entity.setMultipleSelection(dto.getMultipleSelection());
        if (dto.getStatus() != null) entity.setStatus(dto.getStatus());
    }
}
