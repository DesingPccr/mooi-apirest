package com.mooi.service.business.service;

import com.mooi.service.business.dto.business.BusinessDto;
import com.mooi.service.business.mapper.negocio.BusinessMapper;
import com.mooi.service.business.model.business.Business;
import com.mooi.service.business.repository.negocio.BusinessRepository;

import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class BusinessService {

    private final BusinessRepository businessRepository;
    private final BusinessMapper businessMapper;

    public BusinessService(BusinessRepository businessRepository, BusinessMapper businessMapper) {
        this.businessRepository = businessRepository;
        this.businessMapper = businessMapper;
    }

    public List<BusinessDto> listByOwnerId(Long ownerId) {
        List<Business> businesses = businessRepository.findByOwnerId(ownerId);
        return businessMapper.toDtoList(businesses);
    }
}
