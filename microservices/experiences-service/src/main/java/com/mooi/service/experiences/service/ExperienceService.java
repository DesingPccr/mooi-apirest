package com.mooi.service.experiences.service;

import com.mooi.service.experiences.exceptions.ExperiencesException;
import com.mooi.service.experiences.model.Experience;
import com.mooi.service.experiences.repository.ExperiencesRepository;
import com.mooi.service.experiences.request.ExperiencesRequest;
import com.mooi.service.experiences.response.ExperiencesResponse;
import com.mooi.service.experiences.util.DateHelper;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.io.Serial;
import java.io.Serializable;
import java.util.UUID;

@Service
public class ExperienceService implements Serializable {
    @Serial
    private static final long serialVersionUID = -7708222304254889351L;

    @Autowired
    private ExperiencesRepository experiencesRepository;

   @Transactional
    public ExperiencesResponse createExperience(ExperiencesRequest experiencesRequest) throws ExperiencesException {
        Experience experience = new Experience(
                                                UUID.randomUUID(),
                                                DateHelper.crearDate(),
                                                experiencesRequest.getIdBranch().longValue(),
                                                experiencesRequest.getIdStatus(),
                                                experiencesRequest.getIndProgramationExperience(),
                                                experiencesRequest.getIndRepeatMounthly(),
                                                experiencesRequest.getIndAcceptTerms(),
                                                null,
                                                DateHelper.crearDate()
                                        );

        experiencesRepository.save(experience);
        return ExperiencesResponse.builder().build();
    }
}
