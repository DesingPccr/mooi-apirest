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

@RestController
@RequestMapping("/ipinfo")
public class IpInfoController {

    private static final Logger logger = LoggerFactory.getLogger(IpInfoController.class);

    @Autowired
    GeoLocationService geoLocationService;

    @GetMapping("/public")
    public ResponseEntity<String> getGeoInfo(HttpServletRequest request) {
        try {
//            String ip = request.getRemoteAddr(); // Puedes usar X-Forwarded-For si estás detrás de proxy
//            String location = geoLocationService.getLocation(ip);
//            return ResponseEntity.ok(location);
            String ip = request.getHeader("X-Forwarded-For");
            if (ip == null || ip.isEmpty()) {
                ip = request.getRemoteAddr();
            }
            String location = geoLocationService.getLocation(ip);
            return ResponseEntity.ok(location);
        } catch (Exception e) {
            // Loguea el error para diagnóstico
            logger.error("Error obteniendo ubicación para IP", e);
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("No se pudo obtener la ubicación de la IP.");
        }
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