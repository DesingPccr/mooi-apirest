package com.mooi.service.catalog.controller;

import com.mooi.service.catalog.dto.location.CountryDto;
import com.mooi.service.catalog.dto.location.CountryRequest;
import com.mooi.service.catalog.service.location.CountryService;
import com.mooi.shared.constants.MessageConstants;
import com.mooi.shared.dto.ApiResponse;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/country")
public class CountryController {
    
    private final CountryService countryService;
    
    public CountryController(CountryService countryService) {
        this.countryService = countryService;
    }

    @GetMapping("/public")
    public List<CountryDto> getPublic() {
        return countryService.getPublic();
    }

    @GetMapping("/public/{name}")
    public CountryDto getPublicByName(@PathVariable String name) {
        return countryService.getPublicByName(name);
    }

    // Métodos CRUD solo accesibles por usuarios con rol ADMIN
    @GetMapping("/private")
    @PreAuthorize("hasRole('developer')")
    public List<CountryDto> getPrivate() {
        return countryService.getPrivate();
    }

    @PostMapping("/private")
    @PreAuthorize("hasRole('developer')")
    public CountryDto create(@RequestBody CountryDto dto) {
        return countryService.create(dto);
    }

    @PutMapping("/private/{guid}")
    @PreAuthorize("hasRole('developer')")
    public ResponseEntity<ApiResponse<String>>  update(@PathVariable UUID guid,
                                                       @RequestBody CountryRequest request,
                                                       HttpServletRequest servletRequest) {
        try {
            countryService.update(guid, request);
            return ResponseEntity.ok(new ApiResponse<>(
                    true,
                    MessageConstants.COUNTRY_EDIT_SUCCESS,
                    null,
                    servletRequest.getRequestURI(),
                    HttpStatus.OK.value()
            ));
        }  catch (Exception ex) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new ApiResponse<>(
                    false,
                    MessageConstants.COUNTRY_EDIT_ERROR + ex.getMessage(),
                    null,
                    servletRequest.getRequestURI(),
                    HttpStatus.BAD_REQUEST.value()
            ));
        }
    }

//    @DeleteMapping("/private/{id}")
//    @PreAuthorize("hasRole('developer')")
//    public void delete(@PathVariable Long id) {
//        countryService.delete(id);
//    }
}
