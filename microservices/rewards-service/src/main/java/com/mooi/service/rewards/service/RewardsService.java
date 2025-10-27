package com.mooi.service.rewards.service;

import com.mooi.service.rewards.dto.RewardsBrachDto;
import com.mooi.service.rewards.exception.RewardsException;
import com.mooi.service.rewards.model.*;
import com.mooi.service.rewards.repository.RewardsRepository;
import com.mooi.service.rewards.request.RewardsRequest;
import com.mooi.service.rewards.response.RewardsResponse;
import com.mooi.service.rewards.util.DateHelper;
import com.mooi.service.rewards.util.enums.EnumMensajeApi;
import com.mooi.service.rewards.util.enums.EnumNivelErrorApi;
import jakarta.transaction.Transactional;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

import java.lang.invoke.MethodHandles;
import java.lang.reflect.Array;
import java.math.BigInteger;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.UUID;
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
                                    DateHelper.crearDate()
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
                                                        request.getRewardsDetail().getTypeDishCategoryRewards().longValue(),
                                                        null,
                                                        request.getRewardsDetail().getTypeDishCategoryDetailRewards().longValue()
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
}
