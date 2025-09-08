package com.mooi.service.promotions.controller;

import com.mooi.service.promotions.response.PromotionsBranchesResponse;
import com.mooi.service.promotions.request.PromotionsRequest;
import com.mooi.service.promotions.response.PromotionsConfigDayReponse;
import com.mooi.service.promotions.response.PromotionsResponse;
import com.mooi.service.promotions.exception.PromotionsException;
import com.mooi.service.promotions.service.PromotionsService;
import com.mooi.shared.dto.ApiResponse;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

@Validated
@RestController
@RequestMapping("/promociones")
public class PromocionesController {

    @Autowired
    private PromotionsService promotionsService;

    @PostMapping(value = "/created", consumes = MediaType.APPLICATION_JSON_VALUE, produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<ApiResponse<PromotionsResponse>> createPromocion(@Valid @RequestBody PromotionsRequest request) throws PromotionsException {
        PromotionsResponse response = promotionsService.createPromotion(request);
        return new ResponseEntity<>(new ApiResponse<>(PromotionsResponse.builder().build()), HttpStatus.CREATED);
    }

    @GetMapping(value = "/branches")
    public ResponseEntity<ApiResponse<PromotionsBranchesResponse>> consultBranch(@RequestParam("idBrach") Long idBranch) throws PromotionsException{
        return new ResponseEntity<>(new ApiResponse<>(promotionsService.getBranchesPromotions(idBranch)), HttpStatus.OK);
    }

    @GetMapping(value = "/configDay")
    public ResponseEntity<ApiResponse<PromotionsConfigDayReponse>> getConfigDayPromotions() throws PromotionsException{
        return new ResponseEntity<>(new ApiResponse<>(promotionsService.getConfigDayPromotions()), HttpStatus.OK);
    }
}
