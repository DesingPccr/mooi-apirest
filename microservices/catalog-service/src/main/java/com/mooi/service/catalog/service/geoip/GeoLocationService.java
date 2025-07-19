package com.mooi.service.catalog.service.geoip;

import com.maxmind.geoip2.DatabaseReader;
import com.maxmind.geoip2.model.CityResponse;
import jakarta.annotation.PostConstruct;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.io.InputStream;
import java.net.InetAddress;

@Slf4j
@Service
public class GeoLocationService {

    private DatabaseReader dbReader;

    @PostConstruct
    public void init() {
        try {
            InputStream database = getClass().getClassLoader().getResourceAsStream("geo/GeoLite2-City.mmdb");
            if (database == null) {
                throw new RuntimeException("GeoLite2-City.mmdb no encontrado en resources");
            }
            dbReader = new DatabaseReader.Builder(database).build();
        } catch (Exception e) {
            log.error("Error inicializando MaxMind GeoIP2", e);
        }
    }

    public String getLocation(String ip) {
        try {
            InetAddress ipAddress = InetAddress.getByName(ip);
            CityResponse response = dbReader.city(ipAddress);

            String country = response.getCountry().getName();       // Perú
            String state = response.getMostSpecificSubdivision().getName(); // Lima
            String city = response.getCity().getName();             // Lima
            String postal = response.getPostal().getCode();         // 15001
            String isoCode = response.getCountry().getIsoCode();    // PE

            return String.format(
                    "{\"ip\":\"%s\",\"country\":\"%s\",\"state\":\"%s\",\"city\":\"%s\",\"postal\":\"%s\",\"isoCode\":\"%s\"}",
                    ip, country, state, city, postal, isoCode
            );

        } catch (Exception e) {
            log.warn("No se pudo obtener la geolocalización para IP: {}", ip, e);
            return String.format("{\"ip\":\"%s\",\"error\":\"No se pudo determinar la ubicación\"}", ip);
        }
    }
}