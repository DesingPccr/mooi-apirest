package com.mooi.service.rewards.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@Validated
@RestController
@RequestMapping("/rewards")
public class RewardController {

    @GetMapping("/health")
    public ResponseEntity<String> healthCheck() {
        return ResponseEntity.ok("Rewards service is up and running!");
    }

    // Add more endpoints here as needed
    @GetMapping
    public ResponseEntity<String> getRewards() {
        return ResponseEntity.ok("List of rewards will be returned here");
    }
}
