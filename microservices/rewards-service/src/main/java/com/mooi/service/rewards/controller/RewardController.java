package com.mooi.service.rewards.controller;

import com.mooi.service.rewards.exception.RewardsException;
import com.mooi.service.rewards.request.RewardsRequest;
import com.mooi.service.rewards.response.RewardsResponse;
import com.mooi.service.rewards.service.RewardsService;
import com.mooi.shared.dto.ApiResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

@Validated
@RestController
@RequestMapping("/rewards")
public class RewardController {

    @Autowired
    private RewardsService rewardsService;

    @PostMapping("/created")
    public ResponseEntity<ApiResponse<RewardsResponse>> createdRewards(@Validated @RequestBody RewardsRequest rewardsRequest) throws RewardsException {
        return new ResponseEntity<>(new ApiResponse<>(rewardsService.createRewards(rewardsRequest)), HttpStatus.OK);
    }

}
