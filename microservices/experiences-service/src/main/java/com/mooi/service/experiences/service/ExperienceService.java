package com.mooi.service.experiences.service;

import com.mooi.service.experiences.exceptions.ExperiencesException;
import com.mooi.service.experiences.model.Experience;
import com.mooi.service.experiences.model.ExperienceCategory;
import com.mooi.service.experiences.model.ExperienceDetail;
import com.mooi.service.experiences.repository.ExperiencesRepository;
import com.mooi.service.experiences.request.ExperiencesRequest;
import com.mooi.service.experiences.response.ExperiencesResponse;
import com.mooi.service.experiences.util.DateHelper;
import jakarta.transaction.Transactional;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.io.Serial;
import java.io.Serializable;
import java.lang.invoke.MethodHandles;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.Collections;
import java.util.UUID;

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
        Experience experience = new Experience(
                                                UUID.randomUUID(),
                                                DateHelper.crearDate(),
                                                experiencesRequest.getIdBranch().longValue(),
                                                experiencesRequest.getIdStatus(),
                                                experiencesRequest.getIndProgramationExperience(),
                                                experiencesRequest.getIndRepeatMounthly(),
                                                experiencesRequest.getIndAcceptTerms(),
                                                null,
                                                experiencesRequest.getIndProgramationExperience()? experiencesRequest.getDateProgramationExperience():null
                                        );

       ExperienceDetail experienceDetail = createExperienceDetail(experiencesRequest,experience);
        logger.info(" :: Se procede a guardar la experiencia ::");
        experience.setDetails(Collections.singletonList(experienceDetail));

        experiencesRepository.save(experience);

        return ExperiencesResponse.builder().build();
    }

    private ExperienceDetail createExperienceDetail(ExperiencesRequest experiencesRequest, Experience experience) {
        DateTimeFormatter TIME_FORMATTER = DateTimeFormatter.ofPattern("HH:mm");

        LocalTime startTime = LocalTime.parse(experiencesRequest.getExperienceDetailDto().getStartTime(), TIME_FORMATTER);
        LocalTime endTime = LocalTime.parse(experiencesRequest.getExperienceDetailDto().getEndTime(), TIME_FORMATTER);
        logger.info(" :: Create ExperienceDetail Start Date and End Date ::{} :: {}",startTime,endTime);

        ExperienceCategory experienceCategory = new ExperienceCategory(experiencesRequest.getExperienceDetailDto().getIdCategory().longValue());
        logger.info(":: Create Experience Category :: {}", experienceCategory);

        return new ExperienceDetail(
                                    experience,
                                    experiencesRequest.getExperienceDetailDto().isProgramation() ?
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
                                    experiencesRequest.getExperienceDetailDto().isProgramation()
                                );
    }
}
