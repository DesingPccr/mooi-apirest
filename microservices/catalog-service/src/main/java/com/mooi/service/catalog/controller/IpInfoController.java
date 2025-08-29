package com.mooi.service.catalog.controller;

import com.mooi.service.catalog.dto.location.GeoLocationResponse;
import com.mooi.service.catalog.service.geoip.GeoLocationService;
import jakarta.servlet.http.HttpServletRequest;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/ipinfo")
public class IpInfoController {

    private static final Logger logger = LoggerFactory.getLogger(IpInfoController.class);

    @Autowired
    GeoLocationService geoLocationService;

    @GetMapping("/public")
    public ResponseEntity<GeoLocationResponse> getGeoInfo(HttpServletRequest request) {
        try {
            String ip = getClientIp(request);
            GeoLocationResponse location = geoLocationService.getLocation(ip);
            return ResponseEntity.ok(location);
        } catch (Exception e) {
            logger.error("Error al obtener la geolocalización", e);
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }

    private String getClientIp(HttpServletRequest request) {
        String header = request.getHeader("X-Forwarded-For");
        if (header != null && !header.isEmpty() && !"unknown".equalsIgnoreCase(header)) {
            return header.split(",")[0].trim();
        }
        return request.getRemoteAddr();
    }
}