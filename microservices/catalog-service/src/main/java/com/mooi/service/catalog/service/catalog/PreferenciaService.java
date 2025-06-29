package com.mooi.service.catalog.service.catalog;

import com.mooi.service.catalog.dto.catalog.MaestroDto;
import com.mooi.service.catalog.dto.catalog.PreferenciaDto;
import com.mooi.service.catalog.mapper.catalog.PreferenciaMapper;
import com.mooi.service.catalog.model.catalog.Maestro;
import com.mooi.service.catalog.model.catalog.Preferencia;
import com.mooi.service.catalog.repository.catalog.PreferenciaRepository;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
public class PreferenciaService {
    private final PreferenciaRepository preferenciaRepository;
    private final PreferenciaMapper preferenciaMapper;

    public PreferenciaService(PreferenciaRepository preferenciaRepository, PreferenciaMapper preferenciaMapper) {
        this.preferenciaRepository = preferenciaRepository;
        this.preferenciaMapper = preferenciaMapper;
    }

    public List<PreferenciaDto> getPrivate() {
//        return preferenciaMapper.toPrivateDtoList(preferenciaRepository.findAllPrivate());
        return preferenciaRepository.findAllPrivate();
    }

    public PreferenciaDto create(PreferenciaDto dto) {
        Preferencia preferencia = new Preferencia();
        preferencia.setQuestion(dto.getQuestion());
        preferencia.setProfileStatus(dto.getProfileStatus());
        preferencia.setMultipleSelection(dto.getMultipleSelection());
        preferencia.setStatus(dto.getStatus());
        preferencia.setMaestro(dto.getMaestro());

        Preferencia saved = preferenciaRepository.save(preferencia);
        return preferenciaMapper.toPrivateDto(saved);
    }

    public void update(UUID guid, PreferenciaDto dto) {
        var preferencia = preferenciaRepository.findByGuid(guid);
        if (preferencia == null) {
            throw new EntityNotFoundException("Preferencia not found with guid: " + guid);
        }
        preferenciaMapper.updateEntityFromDto(dto, preferencia);
        preferenciaRepository.save(preferencia);
    }
}
