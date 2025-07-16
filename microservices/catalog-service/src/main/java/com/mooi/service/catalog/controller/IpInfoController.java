package com.mooi.service.catalog.controller;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestClientException;
import org.springframework.web.client.RestTemplate;

@CrossOrigin(origins = "*")
@RestController
@RequestMapping("/ipinfo")
public class IpInfoController {

    private static final Logger logger = LoggerFactory.getLogger(IpInfoController.class);

    @GetMapping("/public")
    public ResponseEntity<String> getIpInfo() {
        try {
            RestTemplate restTemplate = new RestTemplate();
            String url = "http://ip-api.com/json"; // usa http en backend
            String result = restTemplate.getForObject(url, String.class);
            return ResponseEntity.ok(result);
        } catch (RestClientException e) {
            logger.error("Error al obtener la IP pública: {}", e.getMessage(), e);
            return ResponseEntity.status(500).body("No se pudo obtener la información de IP.");
        } catch (Exception e) {
            logger.error("Error inesperado al obtener la IP: {}", e.getMessage(), e);
            return ResponseEntity.status(500).body("Error inesperado al procesar la solicitud.");
        }
    }
}