package com.mooi.service.experiences.controller;

import com.mooi.service.experiences.exceptions.ExperiencesException;
import com.mooi.service.experiences.request.ExperiencesRequest;
import com.mooi.service.experiences.response.ExperiencesResponse;
import com.mooi.service.experiences.service.ExperienceService;
import com.mooi.shared.dto.ApiResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@Validated
@RestController
@RequestMapping("/experiencias")
public class ExperiencesController {

    @Autowired
    private ExperienceService experienceService;

    @PostMapping(value = "/created")
    public ResponseEntity<ApiResponse<ExperiencesResponse>> createExperience(@Validated @RequestBody ExperiencesRequest experiencesRequest) throws ExperiencesException {
        return new ResponseEntity<>(new ApiResponse<>(experienceService.createExperience(experiencesRequest)), HttpStatus.CREATED);
    }

   @PutMapping(value = "/updated")
    public ResponseEntity<ApiResponse<ExperiencesResponse>> updateExperience(@Validated @RequestBody ExperiencesRequest experiencesRequest) throws ExperiencesException {
        return new ResponseEntity<>(new ApiResponse<>(experienceService.updateExperience(experiencesRequest)), HttpStatus.OK);
    }
}
