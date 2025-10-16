package com.mooi.service.menu.controller;

import com.mooi.service.menu.exception.MenuException;
import com.mooi.service.menu.response.MenuAllResponse;
import com.mooi.service.menu.response.MenuResponse;
import com.mooi.service.menu.response.request.MenuRequest;
import com.mooi.service.menu.service.MenuService;
import com.mooi.shared.dto.ApiResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.math.BigInteger;

@Validated
@RestController
@RequestMapping("/menu")
public class MenuController {

    @Autowired
    private MenuService menuService;


    @PostMapping(value = "/created")
    public ResponseEntity<ApiResponse<MenuResponse>> createMenu(@Validated @RequestBody MenuRequest menuRequest) throws MenuException {
        return new ResponseEntity<>(new ApiResponse<>(menuService.createMenuDish(menuRequest)), HttpStatus.OK);
    }

    @GetMapping(value = "/select")
    public ResponseEntity<ApiResponse<MenuAllResponse>> selectByKeyMenuDish(@RequestParam("idBranch") BigInteger idBranch) throws MenuException {
        return new ResponseEntity<>(new ApiResponse<>(menuService.selectMenuAll(idBranch)), HttpStatus.OK);
    }
}
