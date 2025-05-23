package com.mooi.service.catalog.service;

import com.mooi.service.catalog.dto.PaisAdminDto;
import com.mooi.service.catalog.dto.PaisMobileDto;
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

    public List<PaisMobileDto> getBasicCountryList() {
        return paisMapper.toMobileDtoList(paisRepository.findAll());
    }

    public List<PaisAdminDto> getFullCountryList() {
        return paisMapper.toAdminDtoList(paisRepository.findAll());
    }

//    public List<PaisAdminDto> getCountriesForAdmin() {
//        return paisMapper.toAdminDtoList(paisRepository.findAll());
//    }

    public PaisAdminDto create(PaisAdminDto dto) {
        Pais entity = paisMapper.toEntity(dto);
        Pais saved = paisRepository.save(entity);
        return paisMapper.toAdminDto(saved);
    }

    public PaisAdminDto update(Long id, PaisAdminDto dto) {
        Pais pais = paisRepository.findById(id).orElseThrow(() -> new EntityNotFoundException("Country not found"));
//        return paisMapper.toAdminDto(paisRepository.findAll());

        paisMapper.updateEntityFormDto(dto, pais);
        Pais updated = paisRepository.save(pais);
        return paisMapper.toAdminDto(updated);
    }

    public void delete(Long id) {
        if(!paisRepository.existsById(id)) {
            throw new EntityNotFoundException("Country not found");
        }

        Pais pais = paisRepository.findById(id).orElseThrow(() -> new EntityNotFoundException("Country not found"));
        PaisAdminDto dto = paisMapper.toAdminDto(pais);
        dto.setEstado(StatusConstants.DELETED);
        paisMapper.updateEntityFormDto(dto, pais);
        paisRepository.save(pais);
    }
}
