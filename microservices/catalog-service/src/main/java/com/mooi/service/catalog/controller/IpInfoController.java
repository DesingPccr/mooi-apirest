package com.mooi.service.catalog.controller;

import com.mooi.service.catalog.service.geoip.GeoLocationService;
import jakarta.servlet.http.HttpServletRequest;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.autoconfigure.AutoConfigureOrder;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestClientException;
import org.springframework.web.client.RestTemplate;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/ipinfo")
public class IpInfoController {

    private static final Logger logger = LoggerFactory.getLogger(IpInfoController.class);

    @Autowired
    GeoLocationService geoLocationService;

    @GetMapping("/public")
    public ResponseEntity<Map<String, Object>> getGeoInfo(HttpServletRequest request) {
        Map<String, Object> response = new HashMap<>();
        try {
            String ip = getClientIp(request);
            String location = geoLocationService.getLocation(ip);
            response.put("ip", ip);
            response.put("location", location);
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            response.put("error", "No se pudo determinar la ubicación");
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(response);
        }
    }

    private String getClientIp(HttpServletRequest request) {
        String header = request.getHeader("X-Forwarded-For");
        if (header != null && !header.isEmpty() && !"unknown".equalsIgnoreCase(header)) {
            return header.split(",")[0].trim();
        }
        return request.getRemoteAddr();
    }

//    @GetMapping("/public")
//    public ResponseEntity<String> getIpInfo() {
//        try {
//            RestTemplate restTemplate = new RestTemplate();
//            String url = "http://ip-api.com/json"; // usa http en backend
//            String result = restTemplate.getForObject(url, String.class);
//            return ResponseEntity.ok(result);
//        } catch (RestClientException e) {
//            logger.error("Error al obtener la IP pública: {}", e.getMessage(), e);
//            return ResponseEntity.status(500).body("No se pudo obtener la información de IP.");
//        } catch (Exception e) {
//            logger.error("Error inesperado al obtener la IP: {}", e.getMessage(), e);
//            return ResponseEntity.status(500).body("Error inesperado al procesar la solicitud.");
//        }
//    }
}