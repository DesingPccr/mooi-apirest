package com.mooi.service.promotions.service;

import com.mooi.service.promotions.dto.*;
import com.mooi.service.promotions.model.*;
import com.mooi.service.promotions.request.PromotionsUpdateRequest;
import com.mooi.service.promotions.response.PromotionsBranchesResponse;
import com.mooi.service.promotions.request.PromotionsRequest;
import com.mooi.service.promotions.response.PromotionsConfigDayReponse;
import com.mooi.service.promotions.response.PromotionsResponse;
import com.mooi.service.promotions.exception.PromotionsException;
import com.mooi.service.promotions.repository.PromotionsRepository;
import com.mooi.service.promotions.util.DateHelper;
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
import java.time.format.DateTimeFormatter;
import java.util.*;
import java.util.stream.Collectors;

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
        Promotions promotion = new Promotions(
                                            request.getIdImages(),
                                            request.getIdStatus(),
                                            UUID.randomUUID(),
                                            new ArrayList<>(),
                                            request.getIndRepeatMonthly(),
                                            request.getIdBusiness()
                                    );
        logger.info("Creating promotion {}", promotion);

        List<PromotionsBranch> branches = request.getPromotionsBranch().stream()
                                                                        .filter(promotionsBranchDto -> promotionsBranchDto.getIndActive())
                                                                        .map(promotionsBranchDto -> {
                                                                            return new PromotionsBranch(
                                                                                                        promotionsBranchDto.getIdBranch().longValue(),
                                                                                                        true,
                                                                                                        promotion,
                                                                                                        DateHelper.crearDate()
                                                                                                      );
                                                                        }).collect(Collectors.toList());

        promotion.setPromotionsBranch(branches);
        logger.info("Creating promotion {}", branches.toString());

        PromotionsDetalle detalle = createPromotionsDetalle(request, TIME_FORMATTER, promotion);
        promotion.setDetalle(detalle);
        /**
         * Se guarda la promotions y el detalle de la promoción
         */
        Promotions promotionsConfigDay = this.promotionsRepository.save(promotion);
        logger.info("Promotions config day: {}", promotionsConfigDay.toString());

        if (promotionsConfigDay.getIdPromotions() == null) {
            logger.error("Error al guardar la promoción");
            throw new PromotionsException(HttpStatus.CONFLICT, EnumNivelErrorApi.SERVICIO, EnumMensajeApi.MOOIAPI03);
        }

        request.getTypeConfigDay().forEach(dayConfig -> {
            PromotionsConfigDayBusiness configDayBusiness = new PromotionsConfigDayBusiness(
                    new PromotionsConfigDay(dayConfig.getIdTypeConfigDay()),
                    promotionsConfigDay,
                    DateHelper.crearDate(),
                    true
            );
            promotionsConfigDay.getConfigDayBusinesses().add(configDayBusiness);
            logger.info("Config day business: {}", configDayBusiness.toString());
        });
        /**
         * Se realiza el guardado final con los Id obtenidos para ConfigDayBusiness
         */
        this.promotionsRepository.save(promotionsConfigDay);
        logger.info("Promocion guardado exitosamente :: {}", promotionsConfigDay.toString());

        return PromotionsResponse.builder()
                                .idPromotions(promotionsConfigDay.getIdPromotions().longValue())
                                .promotionsTitle(promotion.getDetalle().getPromotionsTitle())
                                .promotionsDesc(promotion.getDetalle().getPromotionsDesc())
                                .idTypeCustomer(promotion.getDetalle().getIdTypeCustomer().longValue())
                                .startDay(promotionsConfigDay.getDetalle().getStartDay())
                                .endDay(promotionsConfigDay.getDetalle().getEndDay())
                                .build();

    }

    private PromotionsDetalle createPromotionsDetalle(PromotionsRequest request, DateTimeFormatter TIME_FORMATTER, Promotions promotion) {
        LocalTime startTime = LocalTime.parse(request.getStartTime(), TIME_FORMATTER);
        LocalTime endTime = LocalTime.parse(request.getEndTime(), TIME_FORMATTER);
        
        return new PromotionsDetalle(
                                        promotion,
                                        request.getPromotionsTitle(),
                                        request.getPromotionsDesc(),
                                        request.getIdTypeCustomer(),
                                        request.getStartDay(),
                                        request.getEndDay(),
                                        startTime,
                                        endTime
                                    );
    }

    /**
     *
     * @param id
     * @return
     */
    @Transactional(readOnly = true)
    public List<PromotionsResponse> getPromotionById(BigInteger id) throws PromotionsException{
        List<PromotionConfigDto> promotionsConfigDto = promotionsRepository.buscarIdPromotionConfig(id);
        logger.info(":: Select information ConfigDay:: {}",promotionsConfigDto.toString());

        List<PromotionsResponse> response = promotionsConfigDto.stream().map(promotionConfigDto -> {
            List<PromotionConfigDayDto> configDay = promotionsRepository.selectIdPromotionConfigDay(promotionConfigDto.getIdPromotions().intValue());
            logger.info(":: Select configDay Promotions :: {}", configDay.toString());

            List<PromotionsBranchDto> promotionsBranchs = promotionsRepository.selectIdPromotionsBranch(BigInteger.valueOf(promotionConfigDto.getIdPromotions()));
            logger.info(":: Select promotionsBranch Promotions :: {}", promotionsBranchs.toString());

            return PromotionsResponse.builder()
                                    .idPromotions(promotionConfigDto.getIdPromotions())
                                    .promotionsTitle(promotionConfigDto.getTitle())
                                    .promotionsDesc(promotionConfigDto.getDescription())
                                    .idTypeCustomer(promotionConfigDto.getIdTypeCustomer())
                                    .indActive(promotionConfigDto.getIndActive())
                                    .indStatus(promotionConfigDto.getIdStatus())
                                    .descStatus(promotionConfigDto.getDescStatus())
                                    .indRepeatMonthly(Objects.isNull(promotionConfigDto.getIndRepeatMonthly()) ? Boolean.FALSE : promotionConfigDto.getIndRepeatMonthly())
                                    .itemsDetails(
                                        PromotionItemDetailDto.builder()
                                                .startDay(promotionConfigDto.getStartDay())
                                                .endDay(promotionConfigDto.getEndDay())
                                                .hourStart(promotionConfigDto.getStartTime())
                                                .hourEnd(promotionConfigDto.getEndTime())
                                                .descDay(getDescDay(configDay))
                                                .build())
                                    .promotionsBranch(promotionsBranchs)
                                    .build();

        }).collect(Collectors.toList());
        logger.info("Fetching promotion with id: {}", id);
        return response;
    }

    private String getDescDay(List<PromotionConfigDayDto> promotions){
        StringBuilder descDay = new StringBuilder();
        promotions.forEach(day ->{
                descDay.append(day.getDescDay().concat(" "));
        });
        return descDay.toString();
    }

    public PromotionsBranchesResponse getBranchesPromotions(String idBusiness) throws PromotionsException{
        logger.info("Fetching branches with id: {}", idBusiness);
        UUID idBusinessUui = UUID.fromString(idBusiness);
        List<PromotionsBrachesDto> promotions = promotionsRepository.buscarIdBranch(idBusinessUui);

        if(CollectionUtils.isEmpty(promotions)){
            logger.error("No promotions found for idBranch: {}", idBusiness);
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

    @Transactional
    public PromotionsResponse deletePromotion(BigInteger idPromotions) throws PromotionsException {
        try {
            int delete = promotionsRepository.deleteByIdPromotions(idPromotions);
            if(delete ==0){
                logger.error("No se pudo eliminar la promoción con id: {}", idPromotions);
                throw new PromotionsException(HttpStatus.CONFLICT, EnumNivelErrorApi.SERVICIO, EnumMensajeApi.MOOIAPI05);
            }
            return PromotionsResponse.builder()
                                    .idPromotions(idPromotions.longValue())
                                    .build();
        } catch (Exception e) {
            logger.error("No se pudo eliminar la promoción con id: {}", idPromotions);
            throw new PromotionsException(HttpStatus.CONFLICT, EnumNivelErrorApi.SERVICIO, EnumMensajeApi.MOOIAPI05);
        }
    }

    @Transactional(rollbackFor = Exception.class)
    public PromotionsResponse updatePromotion(PromotionsUpdateRequest request) throws PromotionsException{
        DateTimeFormatter TIME_FORMATTER = DateTimeFormatter.ofPattern("HH:mm");
        BigInteger rows = BigInteger.ZERO;

        request.setStartTimeConvert(LocalTime.parse(request.getStartTime(), TIME_FORMATTER));
        request.setEndTimeConvert(LocalTime.parse(request.getEndTime(), TIME_FORMATTER));
        try{
            int updatePromotions = promotionsRepository.updatePromotion(request.getIndRepeatMonthly(),request.getIdPromotions());
            if(updatePromotions ==0){
                logger.error("No se pudo actualizar la promoción con id promotions: {}", request.getIdPromotions());
                throw new PromotionsException(HttpStatus.CONFLICT, EnumNivelErrorApi.SERVICIO, EnumMensajeApi.MOOIAPI06);
            }
            rows = BigInteger.valueOf(promotionsRepository.updatePromotionDetalle(request));
            logger.info(":: Update Promotions Detail ::");

            rows =  BigInteger.valueOf(promotionsRepository.deletePromotionsBranch(request.getIdPromotions()));
            logger.info(":: Delete promotions branch ::{}", rows);

            request.getPromotionsBranch().forEach(promotionsBranchDto -> {
                logger.info(":: Insert promotions branch ::{}", promotionsBranchDto);
                promotionsRepository.insertPromotionsBranch(PromotionsBranchDto.builder()
                                                                    .idBranch(promotionsBranchDto.getIdBranch())
                                                                    .idPromotions(request.getIdPromotions().longValue())
                                                                    .build());
            });

            logger.info(":: Delete Config Day Previes:: {}",request.getTypeConfigDay().toString());
            promotionsRepository.deletePromotionsConfigDayDto(request.getIdPromotions());

            request.getTypeConfigDay().forEach(promotionsConfigDayDto -> {
                logger.info(":: Insert Config Day :: {}", promotionsConfigDayDto);
                promotionsRepository.insertPromotionsConfigDayDto(promotionsConfigDayDto, request.getIdPromotions());
            });

            if(rows.compareTo(BigInteger.ZERO) == BigInteger.ZERO.intValue()){
                logger.error("No se pudo actualizar el detalle de la promoción con id: {}", request.getIdPromotions());
                throw new PromotionsException(HttpStatus.CONFLICT, EnumNivelErrorApi.SERVICIO, EnumMensajeApi.MOOIAPI06);
            }
            return PromotionsResponse.builder()
                                    .idPromotions(request.getIdPromotions().longValue())
                                    .build();
        }catch (Exception e){
            logger.error("No se pudo actualizar la promoción con id: {}", request.getIdPromotions());
            throw new PromotionsException(HttpStatus.CONFLICT, EnumNivelErrorApi.SERVICIO, EnumMensajeApi.MOOIAPI06);
        }
    }

}
