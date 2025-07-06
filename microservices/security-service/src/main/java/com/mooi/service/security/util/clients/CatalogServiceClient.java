package com.mooi.service.security.util.clients;

//import com.mooi.service.security.dto.PaisDto;
import com.mooi.service.security.dto.RegionDto;
import com.mooi.service.security.dto.RoleDto;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name = "catalog-service", url = "${catalog-service.url}")
public interface CatalogServiceClient {

//    @GetMapping("/paises/public/{name}")
//    PaisDto getCountryByName(@PathVariable("name") String name);

    @GetMapping("/roles/public/{name}")
    RoleDto getRoleByName(@PathVariable("name") String name);

    @GetMapping("/region/public/name/{name}")
    RegionDto getRegionByName(@PathVariable("name") String name);
}