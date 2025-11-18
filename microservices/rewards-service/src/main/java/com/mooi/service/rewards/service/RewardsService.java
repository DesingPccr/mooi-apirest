package com.mooi.service.rewards.service;

import com.google.zxing.BarcodeFormat;
import com.google.zxing.MultiFormatWriter;
import com.google.zxing.WriterException;
import com.google.zxing.client.j2se.MatrixToImageWriter;
import com.google.zxing.common.BitMatrix;
import com.google.zxing.qrcode.QRCodeWriter;
import com.mooi.service.rewards.dto.*;
import com.mooi.service.rewards.exception.RewardsException;
import com.mooi.service.rewards.model.*;
import com.mooi.service.rewards.repository.RewardsRepository;
import com.mooi.service.rewards.request.RewardsRequest;
import com.mooi.service.rewards.response.RewardsAllResponse;
import com.mooi.service.rewards.response.RewardsResponse;
import com.mooi.service.rewards.util.DateHelper;
import com.mooi.service.rewards.util.Utils;
import com.mooi.service.rewards.util.enums.EnumMensajeApi;
import com.mooi.service.rewards.util.enums.EnumNivelErrorApi;
import jakarta.transaction.Transactional;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

import javax.imageio.ImageIO;
import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.lang.invoke.MethodHandles;
import java.lang.reflect.Array;
import java.math.BigInteger;
import java.util.*;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class RewardsService {
    private static final Logger logger = LoggerFactory.getLogger(MethodHandles.lookup().lookupClass());

    @Autowired
    private RewardsRepository rewardsRepository;

    /**
     * Ejecuta la creacion de recompensas segun los datos proporcionados en
     * {@link RewardsRequest}.
     *
     * @param request datos de la solicitud de recompensas
     * @return respuesta con los datos de la recompensa
     * @throws RewardsException si ocurre un error durante la ejecucion
     */
    @Transactional
    public RewardsResponse createRewards(RewardsRequest request) throws RewardsException {
        logger.info(":: Create Rewards :: {}", request.toString());
        Integer status =  request.getRewardsDetail().getIndSchedule()?2:1;

        Rewards rewards = new Rewards(
                                    status,
                                    UUID.randomUUID(),
                                    DateHelper.crearDate(),
                                    request.getIdBusiness().longValue()
                                    );
        logger.info(":: Create Rewards :: {}", rewards.toString());

        List<RewardsBranch> branches = request.getRewardsBranch().stream()
                                                                .filter(RewardsBrachDto::getIndActive)
                                                                .map(branch -> {
                                                                    return new RewardsBranch(
                                                                                             branch.getIdBranch().longValue(),
                                                                                            true,
                                                                                            rewards,
                                                                                            DateHelper.crearDate()
                                                                                            );
                                                                }).collect(Collectors.toList());
        rewards.setRewardsBranch(branches);
        logger.info(":: Create Rewards Branches :: {}", rewards.toString());
        RewardsType rewardsType = new RewardsType(
                                                request.getRewardsDetail().getIdTypeRewards().longValue()
                                                );
        logger.info(":: Create Detail Rewards ::");
        RewardsDetail rewardsDetail = new RewardsDetail(
                                                        rewards,
                                                        request.getRewardsDetail().getTitle(),
                                                        request.getRewardsDetail().getDescripcion(),
                                                        request.getRewardsDetail().getIndSchedule(),
                                                        request.getRewardsDetail().getScheduleDate(),
                                                        request.getRewardsDetail().getNumberDaysRewards().intValue(),
                                                        rewardsType,
                                                        request.getRewardsDetail().getNumberRepeatRewards().intValue(),
                                                        request.getRewardsDetail().getNumberStampsRewards().intValue(),
                                                        request.getRewardsDetail().getPolicyRewards(),
                                                        request.getRewardsDetail().getIndTermsConditionsRewards(),
                                                        !Objects.isNull(request.getRewardsDetail().getTypeDishCategoryRewards()) ? request.getRewardsDetail().getTypeDishCategoryRewards().longValue() : null,
                                                        null,
                                                        !Objects.isNull(request.getRewardsDetail().getTypeDishCategoryDetailRewards()) ? request.getRewardsDetail().getTypeDishCategoryDetailRewards().longValue() : null,
                                                        !Objects.isNull(request.getRewardsDetail().getNumberDiscount()) ? request.getRewardsDetail().getNumberDiscount().intValue() : null,
                                                        request.getRewardsDetail().getFreeGiftItem()
                                                        );
        logger.info(":: Created rewards detail {}::", rewardsDetail.toString());
        rewards.setRewardsDetails(Arrays.asList(rewardsDetail));

        logger.info(":: Create Rewards Config Days ::");
        List<RewardsConfigDay> configDays = request.getRewardsDetail().getConfigDaysRewards().stream()
                                                                                            .map(configDay -> {
                                                                                                 return new RewardsConfigDay(
                                                                                                        configDay.getIdConfigDay().longValue(),
                                                                                                        rewardsDetail,
                                                                                                        configDay.getActive(),
                                                                                                        DateHelper.crearDate()
                                                                                                );
                                                                                            }).collect(Collectors.toList());
        rewardsDetail.setRewardsConfigDays(configDays);
        logger.info(":: Created rewards config days {}::", configDays.toString());

        rewardsRepository.save(rewards);
        logger.info(":: Created rewards {}::", rewards.toString());

        if(Objects.isNull(rewards.getIdRewards())){
            logger.error(":: Error Create Rewards :: {}", request.toString());
            throw new RewardsException(HttpStatus.CONFLICT, EnumNivelErrorApi.SERVICIO, EnumMensajeApi.MOOIAPI00);
        }
        logger.info(":: Created rewards {}::", rewards.toString());

        return RewardsResponse.builder()
                            .id(BigInteger.valueOf(rewards.getIdRewards()))
                            .title(rewards.getRewardsDetails().stream().findFirst().get().getTitleRewards())
                            .descripcion(rewards.getRewardsDetails().stream().findFirst().get().getDescriptionRewards())
                            .build();
    }

    /**
     * Busca todas las recompensas de un negocio por su id y devuelve una lista de recompensas con sus respectivas sucursales.
     * @param idBusiness identificador del negocio
     * @return lista de recompensas asociadas al negocio con sus respectivas sucursales
     * @throws RewardsException si ocurre alg n error al buscar las recompensas
     */
    public List<RewardsAllResponse> selectAllRewards(BigInteger idBusiness) throws RewardsException{
        List<RewardsAllResponse> rewardsAllResponseList = new ArrayList<RewardsAllResponse>();
        try{
            logger.info(":: Select All Rewards ::");
            List<RewardsDto> rewardsList = rewardsRepository.getAllRewards(idBusiness);
            logger.info(":: Result Rewards Dto ::{}", rewardsList.toString());

            rewardsAllResponseList = rewardsList.stream().map(rewards -> {
                                                            String typeProgram = "";
                                                            if(!Objects.isNull(rewards.getIdTypeCategories())){
                                                                typeProgram = "Platillo";
                                                            }else if(!Objects.isNull(rewards.getFreeGiftItem())){
                                                                typeProgram = "Producto";
                                                            }else if(!Objects.isNull(rewards.getNumberDiscount())){
                                                                typeProgram = "Descuento";
                                                            }

                                                            List<RewardsBranchDto> branchDtos = rewardsRepository.buscarIdBusinessBranch(BigInteger.valueOf(rewards.getIdRewards()));
                                                            logger.info(":: Select branch to relations ::{}", branchDtos.toString());

                                                            List<RewardsConfigDayDto> rewardsConfigDayDtos = rewardsRepository.buscarIdConfigDay(BigInteger.valueOf(rewards.getIdRewardsDetail()));
                                                            logger.info(":: Select config days relations::{}", rewardsConfigDayDtos.toString());

                                                            return RewardsAllResponse.builder()
                                                                                    .idRewards(BigInteger.valueOf(rewards.getIdRewards()))
                                                                                    .idBusiness(BigInteger.valueOf(rewards.getIdBusiness()))
                                                                                    .idStatus(rewards.getIdStatus())
                                                                                    .descStatus(rewards.getDescStatus())
                                                                                    .idRewardsDetail(BigInteger.valueOf(rewards.getIdRewardsDetail()))
                                                                                    .titleRewards(rewards.getTitleRewards())
                                                                                    .descRewards(rewards.getDescRewards())
                                                                                    .indRewardsSchedule(rewards.getIndRewardsSchedule())
                                                                                    .rewardsScheduleDate(rewards.getRewardsScheduleDate())
                                                                                    .rangeDays(rewards.getRangeDays())
                                                                                    .idTypeRewards(BigInteger.valueOf(rewards.getIdTypeRewards()))
                                                                                    .descTypeRewards(rewards.getDescTypeRewards())
                                                                                    .numberRepeatRewards(rewards.getNumberRepeatRewards())
                                                                                    .numberStampsRewards(rewards.getNumberStampsRewards())
                                                                                    .policiesRewards(rewards.getPoliciesRewards())
                                                                                    .indTermsConditionRewards(rewards.getIndTermsConditionRewards())
                                                                                    .idTypeCategories(!Objects.isNull(rewards.getIdTypeCategories()) ? BigInteger.valueOf(rewards.getIdTypeCategories()) : null)
                                                                                    .descTypeCategories(rewards.getDescTypeCategories())
                                                                                    .idTypeCategoriesDet(!Objects.isNull(rewards.getIdTypeCategoriesDet()) ? BigInteger.valueOf(rewards.getIdTypeCategoriesDet()) : null)
                                                                                    .descTypeCategoriesDet(rewards.getDescTypeCategoriesDet())
                                                                                    .rewardsBranches(branchDtos)
                                                                                    .rewardsConfigDays(rewardsConfigDayDtos)
                                                                                    .numberDiscount(!Objects.isNull(rewards.getNumberDiscount()) ? BigInteger.valueOf(rewards.getNumberDiscount()) : null)
                                                                                    .freeGiftItem(rewards.getFreeGiftItem())
                                                                                    .typeProgram(typeProgram)
                                                                                    .build();
                                                        }).collect(Collectors.toList());
            logger.info(":: Select All Rewards :: {}", rewardsAllResponseList.toString());
            return rewardsAllResponseList;
        }catch (Exception e){
            logger.error(":: Error select by key Rewards :: {}", e.getMessage());
                    throw new RewardsException(HttpStatus.CONFLICT, EnumNivelErrorApi.SERVICIO,EnumMensajeApi.MOOIAPI06);
        }
    }

    /**
     * Busca todas las configuraciones de d as de una recompensa y devuelve una lista de configuraciones de d as con sus respectivas activas.
     * @return lista de configuraciones de d as asociadas a la recompensa con sus respectivas activas
     * @throws RewardsException si ocurre alg n error al buscar las configuraciones
     */
    public List<RewardsCatalogoConfigDayDto> getConfigDayAll() throws RewardsException {
        logger.info(":: Select Config Day ::");
        try {
            List<RewardsCatalogoConfigDayDto> configDayAll = rewardsRepository.getConfigDayAll();

            if(Utils.isEmpty(configDayAll)){
                logger.error(":: Error select By Key Rewards Config Day Rewards ::{}",configDayAll.toString());
                throw new RewardsException(HttpStatus.CONFLICT, EnumNivelErrorApi.SERVICIO, EnumMensajeApi.MOOIAPI08);
            }
            return configDayAll;
        } catch (Exception e) {
            logger.error(":: Error select By Key Rewards Config Day ::{}", e.getMessage());
            throw e;
        }
    }

    /**
     * Actualiza una recompensa seg n el id proporcionado.
     * @param rewardsRequest objeto con informaci n para actualizar la recompensa
     * @return objeto con la informaci n de la recompensa actualizada
     * @throws RewardsException si ocurre un error al actualizar la recompensa
     */
    @Transactional
    public RewardsResponse updateInactiveRewards(RewardsRequest rewardsRequest) throws RewardsException {
        logger.info(":: Update Inactive Rewards ::");
        try {
            BigInteger rows =  BigInteger.valueOf(rewardsRepository.updateInactiveRewards(rewardsRequest.getId(), BigInteger.valueOf(rewardsRequest.getIdStatus())));
            if(rows.compareTo(BigInteger.ZERO) == BigInteger.ZERO.intValue()){
                logger.error(":: Error update By Key Rewards ::");
                throw new RewardsException(HttpStatus.CONFLICT, EnumNivelErrorApi.SERVICIO, EnumMensajeApi.MOOIAPI07);
            }
            return RewardsResponse.builder()
                                .id(rewardsRequest.getId())
                                .build();
        } catch (Exception e) {
            logger.error(":: Error update By Key Rewards ::{}", e.getMessage());
            throw e;
        }
    }

    /**
     * Deletes a reward by its id.
     * @param idRewards the id of the reward to delete
     * @return an object with the id of the deleted reward
     * @throws RewardsException if an error occurs while deleting the reward
     */
    @Transactional
    public RewardsResponse deleteRewards(BigInteger idRewards) throws RewardsException {
        logger.info(":: Delete Rewards ::");
        try {
            BigInteger rows =  BigInteger.valueOf(rewardsRepository.deleteRewards(idRewards));
            if(rows.compareTo(BigInteger.ZERO) == BigInteger.ZERO.intValue()){
                logger.error(":: Error delete By Key Rewards ::");
                throw new RewardsException(HttpStatus.CONFLICT, EnumNivelErrorApi.SERVICIO, EnumMensajeApi.MOOIAPI05);
            }
            return RewardsResponse.builder()
                                .id(idRewards)
                                .build();
        } catch (Exception e) {
            logger.error(":: Error delete By Key Rewards ::{}", e.getMessage());
            throw e;
        }
    }

    /**
     * Consulta todas las sucursales de un negocio por su id y devuelve una lista de sucursales con sus respectivas sucursales.
     * @param idBusiness identificador del negocio
     * @return lista de sucursales asociadas al negocio con sus respectivas sucursales
     * @throws RewardsException si ocurre un error al buscar las sucursales
     */
    public List<RewardsBusinessDto> buscarBranchesByIdBusiness(String idBusiness) throws RewardsException {
        logger.info(":: Select Branches by Id Business ::");
        try {
            UUID idBusinessUui = UUID.fromString(idBusiness);
            List<RewardsBusinessDto> branches = rewardsRepository.buscarIdBusiness(idBusinessUui);
            if(Utils.isEmpty(branches)){
                logger.error(":: Error select By Key Rewards Branches ::");
                throw new RewardsException(HttpStatus.CONFLICT, EnumNivelErrorApi.SERVICIO, EnumMensajeApi.MOOIAPI10);
            }
            return branches;
        } catch (Exception e) {
            logger.error(":: Error select By Key Rewards Branches ::{}", e.getMessage());
            throw e;
        }
    }

    @Transactional
    public RewardsResponse updateRewards(RewardsRequest rewardsRequest) throws RewardsException {
        logger.info(":: Update Rewards Branch ::");
        Integer status =  rewardsRequest.getRewardsDetail().getIndSchedule()?2:1;
        try {
            logger.info(":: Update Rewards ::");
            BigInteger rowsRewards = BigInteger.valueOf(rewardsRepository.updateRewards(rewardsRequest.getId(),BigInteger.valueOf(status)));

            if(rowsRewards.compareTo(BigInteger.ZERO) == BigInteger.ZERO.intValue()){
                logger.error(":: Error update By Key Rewards ::");
                throw new RewardsException(HttpStatus.CONFLICT, EnumNivelErrorApi.SERVICIO, EnumMensajeApi.MOOIAPI07);
            }

            logger.info("::Created Update for  Rewards Detail ::");
            BigInteger rows = BigInteger.valueOf(rewardsRepository.updateRewarsDetail(rewardsRequest.getRewardsDetail()));
            logger.info(":: Update Rewards Detail ::");

            if(!rewardsRequest.getRewardsDetail().getIndSchedule()){
                rewardsRequest.getRewardsDetail().setScheduleDate(null);
            }

            if(!Objects.isNull(rewardsRequest.getRewardsDetail().getTypeDishCategoryRewards())){
                rewardsRequest.getRewardsDetail().setNumberDiscount(null);
                rewardsRequest.getRewardsDetail().setFreeGiftItem(null);
            }

            if(!Objects.isNull(rewardsRequest.getRewardsDetail().getNumberDiscount())){
                rewardsRequest.getRewardsDetail().setFreeGiftItem(null);
                rewardsRequest.getRewardsDetail().setTypeDishCategoryRewards(null);
                rewardsRequest.getRewardsDetail().setTypeDishCategoryDetailRewards(null);
            }

            if(!Objects.isNull(rewardsRequest.getRewardsDetail().getFreeGiftItem())){
                rewardsRequest.getRewardsDetail().setNumberDiscount(null);
                rewardsRequest.getRewardsDetail().setTypeDishCategoryRewards(null);
                rewardsRequest.getRewardsDetail().setTypeDishCategoryDetailRewards(null);
            }

            rewardsRepository.deleteRewardsBranch(rewardsRequest.getId());
            logger.info(":: Update Rewards Branch ::{}", rows);

            rewardsRepository.deleteRewardsConfigDay(rewardsRequest.getRewardsDetail().getId());
            logger.info(":: Update Rewards Config Day ::{}", rows);

            rewardsRequest.getRewardsBranch().stream().forEach(rewardsBranchDto -> {
                logger.info("::Created Update for  Rewards Branch ::");
                rewardsRepository.insertRewardsBranch(RewardsBranchDto.builder()
                                                                        .idBranch(rewardsBranchDto.getIdBranch().longValue())
                                                                        .idRewards(rewardsRequest.getId().longValue())
                                                                        .build());
            });

            rewardsRequest.getRewardsDetail().getConfigDaysRewards().stream().forEach(rewardsConfigDayDto -> {
                logger.info("::Created Update for  Rewards Config Day ::");
                rewardsRepository.insertRewardsConfigDay(RewardsConfigDayDto.builder()
                                                                        .idConfigDay(rewardsConfigDayDto.getIdConfigDay())
                                                                        .idRewardsDetail(rewardsRequest.getRewardsDetail().getId().longValue())
                                                                        .build());
            });

            if(rows.compareTo(BigInteger.ZERO) == BigInteger.ZERO.intValue()){
                logger.error(":: Error update By Key Rewards Branch ::");
                throw new RewardsException(HttpStatus.CONFLICT, EnumNivelErrorApi.SERVICIO, EnumMensajeApi.MOOIAPI07);
            }
            logger.info("::Updated Update for  Rewards Branch ::{}", rewardsRequest.toString());
            return RewardsResponse.builder()
                                    .id(rewardsRequest.getId())
                                    .title(rewardsRequest.getTitle())
                                    .descripcion(rewardsRequest.getDescripcion())
                                    .build();
        } catch (Exception e) {
            logger.error(":: Error update By Key Rewards Branch ::{}", e.getMessage());
            throw e;
        }
    }

    public byte[] createQRCode(BigInteger idRewards) throws RewardsException {
        int width = 250;
        int height = 250;
        String urlPAth =  "http://localhost:8080/api/rewards/rewards/select-rewards-id?idReward=".concat(idRewards.toString());

        logger.info("::Created QR Code ::");
        try {
            BitMatrix matrix = new MultiFormatWriter().encode(urlPAth, BarcodeFormat.QR_CODE, width, height);

            ByteArrayOutputStream baos = new ByteArrayOutputStream();
            MatrixToImageWriter.writeToStream(matrix, "PNG", baos);

            logger.info("::Created QR Code ::", baos.toString());

            return baos.toByteArray();
        } catch (IOException | WriterException e) {
            throw new RuntimeException(e);
        }
    }

    /**
     * Returns a reward by its id.
     * @param idReward the id of the reward to retrieve
     * @return the retrieved reward
     * @throws RewardsException if an error occurs while retrieving the reward
     */
    public RewardsDto getRewardsById(BigInteger idReward) throws RewardsException {
        logger.info(":: Select Rewards by Id ::");
        try {
            RewardsDto rewardsDto = rewardsRepository.getRewardsById(idReward).stream()
                                                                                .findFirst()
                                                                                .orElseThrow(()->
                                                                                    new RewardsException(HttpStatus.CONFLICT, EnumNivelErrorApi.SERVICIO, EnumMensajeApi.MOOIAPI06)
                                                                                );
            if(Utils.isEmpty(rewardsDto)){
                logger.error(":: Error select By Key Rewards ::");
                throw new RewardsException(HttpStatus.CONFLICT, EnumNivelErrorApi.SERVICIO, EnumMensajeApi.MOOIAPI06);
            }
            return rewardsDto;
        } catch (Exception e) {
            logger.error(":: Error select By Key Rewards ::{}", e.getMessage());
            throw e;
        }
    }
}
