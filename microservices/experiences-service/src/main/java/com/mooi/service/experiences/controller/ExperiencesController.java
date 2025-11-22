package com.mooi.service.experiences.controller;

import com.mooi.service.experiences.dto.ConfigCategoryKeyDto;
import com.mooi.service.experiences.dto.ConfigDayKeyDto;
import com.mooi.service.experiences.exceptions.ExperiencesException;
import com.mooi.service.experiences.request.ExperienceInactiveRequest;
import com.mooi.service.experiences.request.ExperiencesRequest;
import com.mooi.service.experiences.response.ExperiencesAllResponse;
import com.mooi.service.experiences.response.ExperiencesResponse;
import com.mooi.service.experiences.service.ExperienceService;
import com.mooi.shared.dto.ApiResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.math.BigInteger;
import java.util.List;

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

    @DeleteMapping(value = "/deleted")
    public ResponseEntity<ApiResponse<ExperiencesResponse>> deleteExperience(@RequestParam("id") BigInteger id) throws ExperiencesException {
        return new ResponseEntity<>(new ApiResponse<>(experienceService.deleteExperience(id)), HttpStatus.OK);
    }

    @GetMapping(value = "/select")
    public ResponseEntity<ApiResponse<List<ExperiencesAllResponse>>> getExperience( @RequestParam("idBusiness") BigInteger idBusiness) throws ExperiencesException {
        return new ResponseEntity<>(new ApiResponse<>(experienceService.getExperience(idBusiness)), HttpStatus.OK);
    }

    @PutMapping(value = "/inactive")
    public ResponseEntity<ApiResponse<ExperiencesResponse>> updateExperienceInActive(@Validated @RequestBody ExperienceInactiveRequest experiencesRequest) throws ExperiencesException {
        return new ResponseEntity<>(new ApiResponse<>(experienceService.updateExperienceInActive(experiencesRequest)), HttpStatus.OK);
    }

    @GetMapping(value = "/configDayAll")
    public ResponseEntity<ApiResponse<List<ConfigDayKeyDto>>> getConfigDayAll() throws ExperiencesException {
        return new ResponseEntity<>(new ApiResponse<>(experienceService.getConfigDayAll()), HttpStatus.OK);
    }

    @GetMapping(value = "/configCategoryAll")
    public ResponseEntity<ApiResponse<List<ConfigCategoryKeyDto>>> getConfigCategoryAll() throws ExperiencesException {
        return new ResponseEntity<>(new ApiResponse<>(experienceService.getConfigCategoryAll()), HttpStatus.OK);
    }

}
