package com.mooi.service.catalog.controller;

import com.maxmind.geoip2.DatabaseReader;
import com.maxmind.geoip2.exception.AddressNotFoundException;
import com.maxmind.geoip2.model.CityResponse;
import com.mooi.service.catalog.dto.location.GeoLocationResponse;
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

import java.io.File;
import java.net.InetAddress;
import java.util.HashMap;
import java.util.Map;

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
//    public ResponseEntity<Map<String, Object>> getGeoInfo(HttpServletRequest request) {
//        Map<String, Object> response = new HashMap<>();
//
//        try {
//            String ip = getClientIp(request);
//            String location = geoLocationService.getLocation(ip);
//            response.put("ip", ip);
//            response.put("location", location);
//            return ResponseEntity.ok(response);
//        } catch (Exception e) {
//            response.put("error", "No se pudo determinar la ubicación");
//            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(response);
//        }
//    }

    private String getClientIp(HttpServletRequest request) {
        String header = request.getHeader("X-Forwarded-For");
        if (header != null && !header.isEmpty() && !"unknown".equalsIgnoreCase(header)) {
            return header.split(",")[0].trim();
        }
        return request.getRemoteAddr();
    }
}