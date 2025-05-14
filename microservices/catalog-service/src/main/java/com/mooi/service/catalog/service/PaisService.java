package com.mooi.service.catalog.service;
//
//public class PaisService {
//}
//



import com.mooi.service.catalog.dto.PaisDto;
import com.mooi.service.catalog.mapper.PaisMapper;
import com.mooi.service.catalog.repository.PaisRepository;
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

    public List<PaisDto> obtenerTodos() {
        return paisMapper.toDtoList(paisRepository.findAll());
    }
}
