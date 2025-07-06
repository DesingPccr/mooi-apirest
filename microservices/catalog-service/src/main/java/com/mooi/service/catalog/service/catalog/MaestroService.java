package com.mooi.service.catalog.service.catalog;

import com.mooi.service.catalog.dto.catalog.MaestroDto;
import com.mooi.service.catalog.dto.ui.MenuDto;
import com.mooi.service.catalog.mapper.catalog.MaestroMapper;
import com.mooi.service.catalog.model.catalog.Maestro;
import com.mooi.service.catalog.model.ui.Menu;
import com.mooi.service.catalog.repository.catalog.MaestroRepository;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
public class MaestroService {
    private final MaestroRepository maestroRepository;
    private final MaestroMapper maestroMapper;

    public MaestroService(MaestroRepository maestroRepository, MaestroMapper maestroMapper) {
        this.maestroRepository = maestroRepository;
        this.maestroMapper = maestroMapper;
    }

    public List<MaestroDto> getPrivate() {
        return maestroMapper.toPrivateDtoList(maestroRepository.findAll());
    }

    public MaestroDto create(MaestroDto dto) {
        Maestro entity = maestroMapper.toEntity(dto);
        Maestro saved = maestroRepository.save(entity);
        return maestroMapper.toPrivateDto(saved);
    }

    public void update (UUID guid, MaestroDto dto) {
        var maestro = maestroRepository.findByGuid(guid);
        if (maestro == null) {
            throw new EntityNotFoundException("Maestro not found with guid: " + guid);
        }
        maestroMapper.updateEntityFromDto(dto, maestro);
        maestroRepository.save(maestro);
    }
}
