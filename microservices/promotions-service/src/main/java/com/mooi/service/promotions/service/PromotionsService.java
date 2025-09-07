package com.mooi.service.promotions.service;

import com.mooi.service.promotions.dto.PromotionsRequest;
import com.mooi.service.promotions.dto.PromotionsResponse;
import com.mooi.service.promotions.model.Promotions;
import com.mooi.service.promotions.model.PromotionsDetalle;
import com.mooi.service.promotions.repository.PromotionsRepository;
import org.apache.commons.lang3.builder.ReflectionToStringBuilder;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.expression.ExpressionException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.lang.invoke.MethodHandles;
import java.math.BigInteger;
import java.util.Objects;


@Service
public class PromotionsService {
    private static final Logger logger = LoggerFactory.getLogger(MethodHandles.lookup().lookupClass());

    @Autowired
    private static PromotionsRepository promotionsRepository;

    /**
     *
     * @param request
     * @return
     */
    @Transactional
    public PromotionsResponse createPromotion(PromotionsRequest request) {
        logger.info("Creating new promotion with title: {}",  ReflectionToStringBuilder.toString(request.getPromotionsTitle()));

        Promotions promotion = new Promotions(request.getIdBranch(),
                request.isIndStatus() ? 1 : 0,
                request.getIdImages(),
                true
        );

        PromotionsDetalle detalle = new PromotionsDetalle(
                promotion, request.getPromotionsTitle(), request.getPromotionsDesc(),
                request.getIdTypeCustomer(),
                request.getIdTypeConfigDay(),
                request.getStartDay(),
                request.getEndDay(),
                request.getStartTime(),
                request.getEndTime(),
                request.getIdInterval());

        promotion.setDetalle(detalle);

        Promotions savedPromotion = promotionsRepository.save(promotion);

        return mapToPromotionResponse(savedPromotion);
    }

    /**
     *
     * @param id
     * @return
     */
    @Transactional(readOnly = true)
    public PromotionsResponse getPromotionById(BigInteger id) {
        logger.info("Fetching promotion with id: {}", id);
        return promotionsRepository.findById(id)
                .map(this::mapToPromotionResponse)
                .orElseThrow(() -> new ExpressionException("Promotion not found with id: " + id));
    }

    /**
     *
     * @param promotion
     * @return
     */
    private PromotionsResponse mapToPromotionResponse(Promotions promotion) {
        if (Objects.isNull(promotion)) {
            throw new IllegalStateException("Promotion detail is missing for promotion: " + promotion.getIdPromotions());
        }
        PromotionsDetalle detalle = promotion.getDetalle();

        if (Objects.isNull(detalle)) {
            throw new IllegalStateException("Promotion detail is missing for promotion: " + promotion.getIdPromotions());
        }

        return PromotionsResponse.builder()
                                .idPromotions(promotion.getIdPromotions())
                                .indActive(promotion.getIndActive())
                                .creationDate(promotion.getCreationDate())
                                .modificationDate(promotion.getModificationDate())
                                .idBranch(promotion.getIdBranch())
                                .indStatus(promotion.getIndStatus())
                                .guid(promotion.getGuid())
                                .promotionsTitle(detalle.getPromotionsTitle())
                                .promotionsDesc(detalle.getPromotionsDesc())
                                .idTypeCustomer(detalle.getIdTypeCustomer())
                                .idTypeConfigDay(detalle.getIdTypeConfigDay())
                                .startDay(detalle.getStartDay())
                                .endDay(detalle.getEndDay())
                                .startTime(detalle.getStartTime())
                                .endTime(detalle.getEndTime())
                                .idInterval(detalle.getIdInterval())
                                .build();
    }
}
