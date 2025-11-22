package com.mooi.service.menu.controller;

import com.mooi.service.menu.dto.DishCatalogCategoriesDetDto;
import com.mooi.service.menu.dto.DishCatalogCategoriesDto;
import com.mooi.service.menu.dto.DishCatalogConfigDayDto;
import com.mooi.service.menu.dto.DishCatalogIngredientsDto;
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
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.math.BigInteger;
import java.util.List;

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
    public ResponseEntity<ApiResponse<List<MenuAllResponse>>> selectByKeyMenuDish(@RequestParam("idBusiness") BigInteger idBusiness) throws MenuException {
        return new ResponseEntity<>(new ApiResponse<>(menuService.selectMenuAll(idBusiness)), HttpStatus.OK);
    }

    @GetMapping("/categories")
    public ResponseEntity<ApiResponse<List<DishCatalogCategoriesDto>>> getDishCatalogCategories() throws MenuException {
        return new ResponseEntity<>(new ApiResponse<>(menuService.getDishCatalogCategories()), HttpStatus.OK);
    }

    @GetMapping("/categoriesDetail")
    public ResponseEntity<ApiResponse<List<DishCatalogCategoriesDetDto>>> getDishCatalogCategoriesDet() throws MenuException {
        return new ResponseEntity<>(new ApiResponse<>(menuService.getDishCatalogCategoriesDet()), HttpStatus.OK);
    }

    @GetMapping("/ingredients")
    public ResponseEntity<ApiResponse<List<DishCatalogIngredientsDto>>> getDishCatalogIngredients() throws MenuException {
        return new ResponseEntity<>(new ApiResponse<>(menuService.getDishCatalogIngredients()), HttpStatus.OK);
    }

    @PutMapping("/inactive")
    public ResponseEntity<ApiResponse<MenuResponse>> updateMenuDish(@Validated @RequestBody MenuRequest menuRequest) throws MenuException {
        return new ResponseEntity<>(new ApiResponse<>(menuService.updateMenuDish(menuRequest)), HttpStatus.OK);
    }

    @GetMapping("/configDay")
    public ResponseEntity<ApiResponse<List<DishCatalogConfigDayDto>>> getConfigDayAll() throws MenuException {
        return new ResponseEntity<>(new ApiResponse<>(menuService.getConfigDayAll()), HttpStatus.OK);
    }

    @DeleteMapping("/delete")
    public ResponseEntity<ApiResponse<MenuResponse>> deleteMenuDish(@RequestParam("idMenuDish") BigInteger idMenuDish) throws MenuException {
        return new ResponseEntity<>(new ApiResponse<>(menuService.deleteMenuDish(idMenuDish)), HttpStatus.OK);
    }

    @PutMapping("/update")
    public ResponseEntity<ApiResponse<MenuResponse>> updateMenuDishDetail(@Validated @RequestBody MenuRequest menuRequest) throws MenuException {
        return new ResponseEntity<>(new ApiResponse<>(menuService.updateMenuDishDetail(menuRequest)), HttpStatus.OK);
    }
}
