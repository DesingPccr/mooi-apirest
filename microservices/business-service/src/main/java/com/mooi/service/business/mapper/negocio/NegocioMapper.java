// package com.mooi.service.business.mapper.negocio;

// import com.mooi.service.business.dto.business.BusinessDto;
// import com.mooi.service.business.model.business.Businesses;
// import org.springframework.stereotype.Component;

// import java.util.List;
// import java.util.stream.Collectors;

// @Component
// public class NegocioMapper {

//     public BusinessDto toPrivateDto(Businesses businesses) {
//         BusinessDto dto = new BusinessDto();
//         dto.setId(businesses.getId());
//         dto.setName(businesses.getName());
//         dto.setDescription(businesses.getDescription());
//         dto.setStatus(businesses.getStatus());
//         dto.setGuid(businesses.getGuid());
//         return dto;
//     }

//     public List<BusinessDto> toPrivateDtoList(List<Businesses> businessesList) {
//         return businessesList.stream()
//                 .map(this::toPrivateDto)
//                 .collect(Collectors.toList());
// //                .toList();
//     }
// }
