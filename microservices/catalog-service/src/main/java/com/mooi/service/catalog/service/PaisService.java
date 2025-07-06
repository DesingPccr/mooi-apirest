package com.mooi.service.catalog.service;

import com.mooi.service.catalog.dto.PaisPrivateDto;
import com.mooi.service.catalog.dto.PaisPublicDto;
import com.mooi.service.catalog.mapper.PaisMapper;
import com.mooi.service.catalog.model.Pais;
import com.mooi.service.catalog.repository.PaisRepository;
import com.mooi.shared.constants.StatusConstants;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PaisService {

    private final PaisRepository paisRepository;
    private final PaisMapper paisMapper;

    public PaisService(PaisRepository paisRepository, PaisMapper paisMapper) {
        this.paisRepository = paisRepository;
        this.paisMapper = paisMapper;
    }

    public PaisPublicDto getPublicCountryByName(String name) {
        Pais pais = paisRepository.findByName(name)
                .orElseThrow(() -> new EntityNotFoundException("País no encontrado: " + name));
        return paisMapper.toPublicDto(pais);
    }

    public List<PaisPublicDto> getPublicCountryList() {
        return paisMapper.toPublicDtoList(paisRepository.findAll());
    }
    public List<PaisPrivateDto> getPrivateCountryList() {
        return paisMapper.toPrivateDtoList(paisRepository.findAll());
    }

    public PaisPrivateDto create(PaisPrivateDto dto) {
        Pais entity = paisMapper.toEntity(dto);
        Pais saved = paisRepository.save(entity);
        return paisMapper.toPrivateDto(saved);
    }

    public PaisPrivateDto update(Long id, PaisPrivateDto dto) {
        Pais pais = paisRepository.findById(id).orElseThrow(() -> new EntityNotFoundException("Country not found"));
//        return paisMapper.toAdminDto(paisRepository.findAll());

        paisMapper.updateEntityFormDto(dto, pais);
        Pais updated = paisRepository.save(pais);
        return paisMapper.toPrivateDto(updated);
    }

    public void delete(Long id) {
        if(!paisRepository.existsById(id)) {
            throw new EntityNotFoundException("Country not found");
        }

        Pais pais = paisRepository.findById(id).orElseThrow(() -> new EntityNotFoundException("Country not found"));
        PaisPrivateDto dto = paisMapper.toPrivateDto(pais);
        dto.setEstado(StatusConstants.DELETED);
        paisMapper.updateEntityFormDto(dto, pais);
        paisRepository.save(pais);
    }
}
