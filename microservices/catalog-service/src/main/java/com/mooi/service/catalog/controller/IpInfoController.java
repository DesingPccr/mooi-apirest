package com.mooi.service.catalog.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestTemplate;

@RestController
@RequestMapping("/ipinfo")
public class IpInfoController {

    @GetMapping("/public")
    public ResponseEntity<String> getIpInfo() {
        RestTemplate restTemplate = new RestTemplate();
        String url = "http://ip-api.com/json"; // usa http en backend
        String result = restTemplate.getForObject(url, String.class);
        return ResponseEntity.ok(result);
    }
}