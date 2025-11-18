package com.mooi.service.promotions.controller;

import com.mooi.service.promotions.request.PromotionsUpdateRequest;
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
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.math.BigInteger;
import java.util.List;

@Validated
@RestController
@RequestMapping("/promociones")
public class PromocionesController {

    @Autowired
    private PromotionsService promotionsService;

    @PostMapping(value = "/created")
    public ResponseEntity<ApiResponse<PromotionsResponse>> createPromocion(@Valid @RequestBody PromotionsRequest request) throws PromotionsException {
        return new ResponseEntity<>(new ApiResponse<>(promotionsService.createPromotion(request)), HttpStatus.CREATED);
    }

    @GetMapping(value = "/branches")
    public ResponseEntity<ApiResponse<PromotionsBranchesResponse>> consultBranch(@RequestParam("idBusiness") String idBusiness) throws PromotionsException{
        return new ResponseEntity<>(new ApiResponse<>(promotionsService.getBranchesPromotions(idBusiness)), HttpStatus.OK);
    }

    @GetMapping(value = "/configDay")
    public ResponseEntity<ApiResponse<PromotionsConfigDayReponse>> getConfigDayPromotions() throws PromotionsException{
        return new ResponseEntity<>(new ApiResponse<>(promotionsService.getConfigDayPromotions()), HttpStatus.OK);
    }

    @GetMapping(value = "/promotion-config")
    public ResponseEntity<ApiResponse<List<PromotionsResponse>>> getPromotionById(@RequestParam("id") BigInteger id) throws PromotionsException{
        return new ResponseEntity<>(new ApiResponse<>(promotionsService.getPromotionById(id)), HttpStatus.OK);
    }

    @DeleteMapping(value = "/promotion-delete")
    public ResponseEntity<ApiResponse<PromotionsResponse>> deletePromotion(@RequestParam("idPromotions") BigInteger id) throws PromotionsException{
        return new ResponseEntity<>(new ApiResponse<>(promotionsService.deletePromotion(id)), HttpStatus.OK);
    }

    @PutMapping(value = "/promotion-update")
    public ResponseEntity<ApiResponse<PromotionsResponse>> updatePromotion(@Valid @RequestBody PromotionsUpdateRequest request) throws PromotionsException{
        return new ResponseEntity<>(new ApiResponse<>(promotionsService.updatePromotion(request)), HttpStatus.OK);
    }
}
