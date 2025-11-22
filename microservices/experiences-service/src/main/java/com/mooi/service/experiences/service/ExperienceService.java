package com.mooi.service.experiences.service;

import com.mooi.service.experiences.dto.*;
import com.mooi.service.experiences.exceptions.ExperiencesException;
import com.mooi.service.experiences.model.*;
import com.mooi.service.experiences.repository.ExperiencesRepository;
import com.mooi.service.experiences.request.ExperienceInactiveRequest;
import com.mooi.service.experiences.request.ExperiencesRequest;
import com.mooi.service.experiences.response.ExperiencesAllResponse;
import com.mooi.service.experiences.response.ExperiencesResponse;
import com.mooi.service.experiences.util.DateHelper;
import com.mooi.service.experiences.util.enums.EnumMensajeApi;
import com.mooi.service.experiences.util.enums.EnumNivelErrorApi;
import jakarta.transaction.Transactional;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

import java.io.Serial;
import java.io.Serializable;
import java.lang.invoke.MethodHandles;
import java.math.BigInteger;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
public class ExperienceService implements Serializable {
    private static final Logger logger = LoggerFactory.getLogger(MethodHandles.lookup().lookupClass());

    @Serial
    private static final long serialVersionUID = -7708222304254889351L;

    @Autowired
    private ExperiencesRepository experiencesRepository;

   @Transactional
    public ExperiencesResponse createExperience(ExperiencesRequest experiencesRequest) throws ExperiencesException {
       logger.info(" ::Creando experiencia :: {}", experiencesRequest.toString());
       Integer status = experiencesRequest.getExperienceDetailDto().getIsProgramation()?2:1;

       Experience experience = new Experience(
                                               UUID.randomUUID(),
                                               DateHelper.crearDate(),
                                               experiencesRequest.getIdBusiness().longValue(),
                                               status,
                                               experiencesRequest.getIndProgramationExperience(),
                                               experiencesRequest.getIndRepeatMounthly(),
                                               experiencesRequest.getIndAcceptTerms(),
                                               null
                                       );

       ExperienceDetail experienceDetail = createExperienceDetail(experiencesRequest, experience);
       logger.info(" :: Se procede a guardar la experiencia ::");
       experience.setDetails(Collections.singletonList(experienceDetail));

       List<ExperienceBranch> branches = experiencesRequest.getExperiencesBranch().stream()
                                                                                   .filter(ExperienceBranchDto::getIndActive)
                                                                                   .map(branch -> {
                                                                                       return new ExperienceBranch(
                                                                                                                   branch.getIdBranch().longValue(),
                                                                                                                   true,
                                                                                                                   experience,
                                                                                                                   DateHelper.crearDate()
                                                                                                                );
                                                                                   }).collect(Collectors.toList());
        experience.setBranches(branches);
        logger.info(":: Crea los branches para la experiencia :: {}", branches.toString());

        logger.info(" :: Se procede a guardar la experiencia detail image ::");
        experienceDetail.setExperienceConfigImage(Collections.singletonList( createExperienceConfigImage(experienceDetail)));


        List<ExperienceConfigDay> experienceConfigDays = experiencesRequest.getExperienceDetailDto()
                                                                            .getExperiencesConfigDayDto().stream()
                                                                                                        .map(experiencesConfigDayDto -> {
                                                                                                           return new ExperienceConfigDay(
                                                                                                                   experiencesConfigDayDto.getIdConfigDay().longValue(),
                                                                                                                   experienceDetail,
                                                                                                                   true,
                                                                                                                   DateHelper.crearDate()
                                                                                                           );
                                                                                                       }).collect(Collectors.toList());
        logger.info(" :: Se procede a guardar la experiencia config day ::");
        experienceDetail.setExperienceConfigDay(experienceConfigDays);

        logger.info(" :: Se procede a guardar la experiencia full ::");
        experiencesRepository.save(experience);

        if (Objects.isNull(experience.getId())) {
           logger.error(":: Error to save experience ::");
           throw new ExperiencesException(HttpStatus.CONFLICT, EnumNivelErrorApi.SERVICIO, EnumMensajeApi.MOOIAPI03);
        }
        logger.info(":: Experience saved successfully ::");
        return ExperiencesResponse.builder()
                               .id(BigInteger.valueOf(experience.getId()))
                               .title(experience.getDetails().stream().findFirst().get().getTitle())
                               .descripcion(experience.getDetails().stream().findFirst().get().getDescription())
                               .build();
   }

    /**
     *
     * @param experienceDetail
     * @return
     * @throws ExperiencesException
     */
   private ExperienceConfigImage createExperienceConfigImage(ExperienceDetail experienceDetail) throws ExperiencesException {
       logger.info(":: Creando ExperienceConfigImage ::");
       ExperienceImageDto experienceImageDto = experiencesRepository.selectKeyIdExperience().stream().findFirst().orElseThrow(() ->
               new ExperiencesException(HttpStatus.CONFLICT, EnumNivelErrorApi.SERVICIO, EnumMensajeApi.MOOIAPI03));

       ExperienceConfigImage experienceImage = new ExperienceConfigImage(
               experienceImageDto.getIdMaestro(),
               experienceImageDto.getIdMaestroDatail(),
               DateHelper.crearDate(),
               experienceDetail
       );
       logger.info(":: ExperienceConfigImage object created successfully :: {}", experienceImage.toString());

       return experienceImage;
   }

    /**
     *
     * @param experiencesRequest
     * @param experience
     * @return
     */
    private ExperienceDetail createExperienceDetail(ExperiencesRequest experiencesRequest, Experience experience) {
        DateTimeFormatter TIME_FORMATTER = DateTimeFormatter.ofPattern("HH:mm");

        LocalTime startTime = LocalTime.parse(experiencesRequest.getExperienceDetailDto().getStartTime(), TIME_FORMATTER);
        LocalTime endTime = LocalTime.parse(experiencesRequest.getExperienceDetailDto().getEndTime(), TIME_FORMATTER);
        logger.info(" :: Create ExperienceDetail Start Date and End Date ::{} :: {}",startTime,endTime);

        ExperienceCategory experienceCategory = new ExperienceCategory(experiencesRequest.getExperienceDetailDto().getIdCategory().longValue());
        logger.info(":: Create Experience Category :: {}", experienceCategory);

        return new ExperienceDetail(
                                    experience,
                                    experiencesRequest.getExperienceDetailDto().getIsProgramation() ?
                                            experiencesRequest.getExperienceDetailDto().getScheduleDate():null,
                                    experiencesRequest.getExperienceDetailDto().getTitle(),
                                    experiencesRequest.getExperienceDetailDto().getDescripcion(),
                                    experienceCategory,
                                    experiencesRequest.getExperienceDetailDto().getCost(),
                                    experiencesRequest.getExperienceDetailDto().getGuestCustomer().longValue(),
                                    experiencesRequest.getExperienceDetailDto().getLimitGuestCustomer(),
                                    experiencesRequest.getExperienceDetailDto().getLimitGuestCustomer() ?
                                            experiencesRequest.getExperienceDetailDto().getMemberGuestCustomer().longValue():null,
                                    startTime,
                                    endTime,
                                    experiencesRequest.getExperienceDetailDto().getIsProgramation()
                                );
    }

    @Transactional
    public ExperiencesResponse updateExperience(ExperiencesRequest experiencesRequest) throws ExperiencesException {
        logger.info(":: Update Experience :: {}", experiencesRequest.toString());
        DateTimeFormatter TIME_FORMATTER = DateTimeFormatter.ofPattern("HH:mm");

        LocalTime startTime = LocalTime.parse(experiencesRequest.getExperienceDetailDto().getStartTime(), TIME_FORMATTER);
        LocalTime endTime = LocalTime.parse(experiencesRequest.getExperienceDetailDto().getEndTime(), TIME_FORMATTER);

        try {
            experiencesRequest.setIdStatus(experiencesRequest.getExperienceDetailDto().getIsProgramation()?2:1);
            logger.info(":: Update Experience Begin:: {}", experiencesRequest.getId());
            experiencesRepository.updateExperience(experiencesRequest);

            if(!experiencesRequest.getExperienceDetailDto().getIsProgramation()){
                experiencesRequest.getExperienceDetailDto().setScheduleDate(null);
            }

            if(!experiencesRequest.getExperienceDetailDto().getLimitGuestCustomer()){
                experiencesRequest.getExperienceDetailDto().setMemberGuestCustomer(null);
            }
            experiencesRepository.updateExperienceDetail(experiencesRequest, startTime, endTime);
            logger.info(":: Update Experience Detail Finish :: {}", experiencesRequest.getId());

            if(!Objects.isNull(experiencesRequest.getExperienceDetailDto().getExperiencesConfigDayDto()) ||
                    !experiencesRequest.getExperienceDetailDto().getExperiencesConfigDayDto().isEmpty()){

                logger.info(":: Inactivating Experience Config Day :: {}", experiencesRequest.getId());
                experiencesRepository.updateExperienceConfigDay(experiencesRequest.getExperienceDetailDto().getId());

                logger.info(":: Update Experience Config Day Begin :: {}", experiencesRequest.getId());
                experiencesRequest.getExperienceDetailDto().getExperiencesConfigDayDto().stream().forEach(experiencesConfigDayDto -> {
                    experiencesRepository.insertExperienceConfigDay(experiencesConfigDayDto.getIdConfigDay(),
                            experiencesRequest.getExperienceDetailDto().getId());
                    logger.info(":: Update Experience Config Day Finish :: {}", experiencesRequest.getExperienceDetailDto().getId());
                });

            }
            logger.info(":: Delete Config Branch Experiences ::");
            experiencesRepository.deleteConfigBranch(experiencesRequest.getId());

            if(!Objects.isNull(experiencesRequest.getExperiencesBranch()) && !experiencesRequest.getExperiencesBranch().isEmpty()){
                experiencesRequest.getExperiencesBranch().stream().forEach(experiencesBranch -> {
                    logger.info(":: Insert config branch ::{}", experiencesBranch);
                    experiencesRepository.insertConfigBranch(experiencesBranch);
                });
            }

            logger.info(":: Update Experience Finish :: {}", experiencesRequest.getId());
            return ExperiencesResponse.builder()
                                    .id(experiencesRequest.getId())
                                    .title(experiencesRequest.getExperienceDetailDto().getTitle())
                                    .descripcion(experiencesRequest.getExperienceDetailDto().getDescripcion())
                                    .build();
        } catch (Exception e) {
            logger.error(":: Error to update experience :: {}", e.getMessage());
            throw new ExperiencesException(HttpStatus.CONFLICT, EnumNivelErrorApi.SERVICIO, EnumMensajeApi.MOOIAPI04);
        }
    }

    @Transactional
    public ExperiencesResponse deleteExperience(BigInteger idExperience) throws ExperiencesException {
        try {
            experiencesRepository.updateExperience(idExperience);
            logger.info(":: Delete Experience :: {}", idExperience);
            return ExperiencesResponse.builder()
                                    .id(idExperience)
                                    .build();
        } catch (Exception e) {
            logger.error(":: Error to update experience :: {}", e.getMessage());
            throw new ExperiencesException(HttpStatus.CONFLICT, EnumNivelErrorApi.SERVICIO, EnumMensajeApi.MOOIAPI05);
        }
    }

    public List<ExperiencesAllResponse> getExperience(BigInteger idBusiness) throws ExperiencesException {
        List<ExperiencesAllResponse> experiencesResponse = new ArrayList<>();
        try {
            logger.info(":: Get Experience :: {}", idBusiness);
            List<ExperienceAllDto> experiences = experiencesRepository.getExperienceAll(idBusiness);


            experiencesResponse = experiences.stream().map(experience -> {
                                                            List<ExperiencesConfigDayDetailDto> configDays = experiencesRepository.getExperienceConfigDay(experience.getIdExperieceDetail());
                                                            List<ExperienceBranchDto> braches = experiencesRepository.getConfigBranches(BigInteger.valueOf(experience.getIdExperience()));

                                                            return ExperiencesAllResponse.experiencesAllResponse()
                                                                                        .idStatus(experience.getIdStatus())
                                                                                        .idExperience(experience.getIdExperience())
                                                                                        .title(experience.getTitle())
                                                                                        .descripcion(experience.getDescripcion())
                                                                                        .idExperieceDetail(experience.getIdExperieceDetail())
                                                                                        .idBusiness(experience.getIdBusiness())
                                                                                        .indRepeatMonth(experience.getIndRepeatMonth())
                                                                                        .indAceptTerms(experience.getIndAceptTerms())
                                                                                        .indProgramationExperience(experience.getIndProgramationExperience())
                                                                                        .indSchedule(experience.getIndSchedule())
                                                                                        .scheduleDate(experience.getScheduleDate())
                                                                                        .idCategory(experience.getIdCategory())
                                                                                        .cost(experience.getCost())
                                                                                        .guestCustomer(experience.getGuestCustomer())
                                                                                        .limitGuestCustomer(experience.getLimitGuestCustomer())
                                                                                        .memberGuestCustomer(experience.getMemberGuestCustomer())
                                                                                        .startTime(experience.getStartTime())
                                                                                        .endTime(experience.getEndTime())
                                                                                        .experiencesConfigDayDto(configDays)
                                                                                        .experiencesBranch(braches)
                                                                                        .build();
                                                    }).collect(Collectors.toList());


            return experiencesResponse;
        } catch (Exception e) {
            logger.error(":: Error to get experience :: {}", e.getMessage());
            throw new ExperiencesException(HttpStatus.CONFLICT, EnumNivelErrorApi.SERVICIO, EnumMensajeApi.MOOIAPI06);
        }
    }

    @Transactional
    public ExperiencesResponse updateExperienceInActive(ExperienceInactiveRequest experienceInactiveRequest) throws ExperiencesException {
        try {
            experiencesRepository.updateExperienceInActive(experienceInactiveRequest.getIdStatus(),experienceInactiveRequest.getIdExperience());
            logger.info(":: Update Experience Inactive :: {}", experienceInactiveRequest.toString());
            return ExperiencesResponse.builder()
                                    .id(experienceInactiveRequest.getIdExperience())
                                    .build();
        } catch (Exception e) {
            logger.error(":: Error to update experience :: {}", e.getMessage());
            throw new ExperiencesException(HttpStatus.CONFLICT, EnumNivelErrorApi.SERVICIO, EnumMensajeApi.MOOIAPI07);
        }
    }

    public List<ConfigDayKeyDto> getConfigDayAll() throws ExperiencesException {
        try {
            logger.info(":: Get Config Day All ::");
            return experiencesRepository.getCongifDayAll();
        } catch (Exception e) {
            logger.error(":: Error to get config day :: {}", e.getMessage());
            throw new ExperiencesException(HttpStatus.CONFLICT, EnumNivelErrorApi.SERVICIO, EnumMensajeApi.MOOIAPI08);
        }
    }

    public List<ConfigCategoryKeyDto> getConfigCategoryAll() throws ExperiencesException {
        try {
                logger.info(":: Get Config Category All ::");
                return experiencesRepository.getConfigCategoryAll();
        }catch (Exception e) {
            logger.error(":: Error to get config category :: {}", e.getMessage());
            throw new ExperiencesException(HttpStatus.CONFLICT, EnumNivelErrorApi.SERVICIO, EnumMensajeApi.MOOIAPI09);
        }
    }
}
