package com.mooi.service.business.service;

import com.mooi.service.business.dto.business.NegocioDto;
import com.mooi.service.business.mapper.negocio.NegocioMapper;
import com.mooi.service.business.repository.negocio.NegocioRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class NegocioService {
    private final NegocioRepository negocioRepository;
    private final NegocioMapper negocioMapper;

    public NegocioService(NegocioRepository negocioRepository, NegocioMapper negocioMapper) {
        this.negocioRepository = negocioRepository;
        this.negocioMapper = negocioMapper;
    }

    public List<NegocioDto> getBusinessesByUser(Long userId) {
        return negocioMapper.toPrivateDtoList(negocioRepository.findAll());
    }
}
