package com.mooi.service.promotions.service;

import com.mooi.service.promotions.dto.PromotionsBrachesDto;
import com.mooi.service.promotions.dto.PromotionsDayConfigDto;
import com.mooi.service.promotions.response.PromotionsBranchesResponse;
import com.mooi.service.promotions.request.PromotionsRequest;
import com.mooi.service.promotions.response.PromotionsConfigDayReponse;
import com.mooi.service.promotions.response.PromotionsResponse;
import com.mooi.service.promotions.exception.PromotionsException;
import com.mooi.service.promotions.model.Promotions;
import com.mooi.service.promotions.model.PromotionsDetalle;
import com.mooi.service.promotions.repository.PromotionsRepository;
import com.mooi.service.promotions.util.enums.EnumMensajeApi;
import com.mooi.service.promotions.util.enums.EnumNivelErrorApi;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.CollectionUtils;

import java.lang.invoke.MethodHandles;
import java.math.BigInteger;
import java.time.LocalTime;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.util.Date;
import java.util.List;
import java.util.Objects;
import java.util.UUID;


@Service
public class PromotionsService {
    private static final Logger logger = LoggerFactory.getLogger(MethodHandles.lookup().lookupClass());

    @Autowired
    private PromotionsRepository promotionsRepository;

    /**
     *
     * @param request
     * @return
     */
    @Transactional
    public PromotionsResponse createPromotion(PromotionsRequest request) throws PromotionsException {
        DateTimeFormatter TIME_FORMATTER = DateTimeFormatter.ofPattern("HH:mm");
        
        Promotions promotion = new Promotions(request.getIdBranch(),
                                              request.getIdImages(),
                                              request.getIdStatus(),
                                              UUID.randomUUID()
                                            );

        PromotionsDetalle detalle = getPromotionsDetalle(request, TIME_FORMATTER, promotion);

        promotion.setDetalle(detalle);

        Promotions savedPromotion = promotionsRepository.save(promotion);

        if (Objects.isNull(promotion.getIdPromotions())) {
            logger.error(":: Error save promotion :: {}", promotion);
            throw new PromotionsException(HttpStatus.CONFLICT, EnumNivelErrorApi.SERVICIO, EnumMensajeApi.MOOIAPI03);
        }

        return mapToPromotionResponse(savedPromotion);
    }

    private static PromotionsDetalle getPromotionsDetalle(PromotionsRequest request, DateTimeFormatter TIME_FORMATTER, Promotions promotion) {
        LocalTime starTime = LocalTime.parse(request.getStartTime(), TIME_FORMATTER);
        logger.info(":: Start Date :: {}", starTime);
        LocalTime endTime = LocalTime.parse(request.getEndTime(), TIME_FORMATTER);
        logger.info(":: End Date :: {}", endTime);

        return new PromotionsDetalle(
                                    promotion, request.getPromotionsTitle(), request.getPromotionsDesc(),
                                    request.getIdTypeCustomer(),
                                    request.getIdTypeConfigDay(),
                                    request.getStartDay(),
                                    request.getEndDay(),
                                    starTime,
                                    endTime
        );
    }

    /**
     *
     * @param id
     * @return
     */
    @Transactional(readOnly = true)
    public PromotionsResponse getPromotionById(BigInteger id) throws PromotionsException{
        logger.info("Fetching promotion with id: {}", id);
        return promotionsRepository.findById(id)
                .map(this::mapToPromotionResponse)
                .orElseThrow(() -> new PromotionsException(HttpStatus.CONFLICT, EnumNivelErrorApi.SERVICIO, EnumMensajeApi.MOOIAPI03));
    }

    /**
     *
     * @param promotion
     * @return
     */
    private PromotionsResponse mapToPromotionResponse(Promotions promotion){
        PromotionsDetalle detalle = promotion.getDetalle();

        return PromotionsResponse.builder()
                                .idPromotions(promotion.getIdPromotions())
                                .creationDate(promotion.getCreationDate())
                                .modificationDate(promotion.getModificationDate())
                                .idBranch(promotion.getIdBranch())
                                .guid(promotion.getGuid())
                                .promotionsTitle(detalle.getPromotionsTitle())
                                .promotionsDesc(detalle.getPromotionsDesc())
                                .idTypeCustomer(detalle.getIdTypeCustomer())
                                .idTypeConfigDay(detalle.getIdTypeConfigDay())
                                .startDay(detalle.getStartDay())
                                .endDay(detalle.getEndDay())
                                .build();
    }

    public PromotionsBranchesResponse getBranchesPromotions(Long idBranch) throws PromotionsException{
        logger.info("Fetching branches with id: {}", idBranch);
        List<PromotionsBrachesDto> promotions = promotionsRepository.buscarIdBranch(idBranch);

        if(CollectionUtils.isEmpty(promotions)){
            logger.error("No promotions found for idBranch: {}", idBranch);
            throw new PromotionsException(HttpStatus.CONFLICT, EnumNivelErrorApi.SERVICIO, EnumMensajeApi.MOOIAPI02);
        }
        return PromotionsBranchesResponse.builder()
                                        .branches(promotions)
                                        .build();
    }

    /**
     *
     * @return
     * @throws PromotionsException
     */
    public PromotionsConfigDayReponse getConfigDayPromotions() throws PromotionsException{
        List<PromotionsDayConfigDto> promotionsDayConfigDtos = promotionsRepository.buscarIdConfigDay();

        if(CollectionUtils.isEmpty(promotionsDayConfigDtos)){
            logger.error("No promotions config day found for idBranch:");
            throw new PromotionsException(HttpStatus.CONFLICT, EnumNivelErrorApi.SERVICIO, EnumMensajeApi.MOOIAPI04);
        }

        return PromotionsConfigDayReponse.builder()
                                        .configDay(promotionsDayConfigDtos)
                                        .build();
    }
}
