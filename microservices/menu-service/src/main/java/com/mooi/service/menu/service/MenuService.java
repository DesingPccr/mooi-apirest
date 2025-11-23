package com.mooi.service.menu.service;

import com.mooi.service.menu.dto.*;
import com.mooi.service.menu.exception.MenuException;
import com.mooi.service.menu.model.*;
import com.mooi.service.menu.repository.MenuRepository;
import com.mooi.service.menu.response.MenuAllResponse;
import com.mooi.service.menu.response.MenuResponse;
import com.mooi.service.menu.response.request.MenuRequest;
import com.mooi.service.menu.util.DateHelper;
import com.mooi.service.menu.util.Utils;
import com.mooi.service.menu.util.enums.EnumMensajeApi;
import com.mooi.service.menu.util.enums.EnumNivelErrorApi;
import jakarta.transaction.Transactional;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

import java.lang.invoke.MethodHandles;
import java.math.BigInteger;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.*;
import java.util.stream.Collectors;

@Service
public class MenuService {
    private static final Logger logger = LoggerFactory.getLogger(MethodHandles.lookup().lookupClass());

    @Autowired
    private MenuRepository menuRepository;

    /**
     * Creates a menu dish.
     * @param menuRequest The menu request data.
     * @return The created menu dish data.
     * @throws MenuException If the creation fails or an exception occurs.
     */
    @Transactional
    public MenuResponse createMenuDish(MenuRequest menuRequest) throws MenuException {
        List<MenuDishDetail> lstMenuDishDetalleList = new ArrayList<MenuDishDetail>();
        logger.info(":: Create Menu :: {}", menuRequest.toString());
        Integer status =  menuRequest.getMenuDetailDto().getIsProgramation()?2:1;

        MenuDish menuDish = new MenuDish(
                                        menuRequest.getIdBusiness().longValue(),
                                        status,
                                        UUID.randomUUID(),
                                        DateHelper.crearDate(),
                                        lstMenuDishDetalleList
                                        );
        logger.info(" :: Se procede a guardar menu detail ::");
        MenuDishDetail menuDishDetalle = createMenuDetail(menuRequest, menuDish);

        logger.info(" :: Se procede a guardar menu config day ::");
        menuDishDetalle.setConfigDays(createMenuConfigDay(menuRequest,menuDishDetalle));

        logger.info(" :: Se procede a guardar menu ingredients cat ::");
        menuDishDetalle.setTypeCategories(createMenuTypeCat(menuRequest, menuDishDetalle));

        menuDish.setMenuDishDetalles(Collections.singletonList(menuDishDetalle));

        List<MenuDishBranch> branches = menuRequest.getMenuDishBranch().stream()
                                                                        .filter(MenuDishBranchDto::getIndActive)
                                                                        .map(branch ->{
                                                                        return new MenuDishBranch(
                                                                                                branch.getIdBranch(),
                                                                                                true,
                                                                                                menuDish,
                                                                                                DateHelper.crearDate()
                                                                                                 );
                                                                        }).collect(Collectors.toList());
        menuDish.setMenuDishBranch(branches);
        logger.info(":: Insert branches :: {}", branches.toString());

        logger.info(" :: Se procede a guardar la menu dish full ::");
        menuRepository.save(menuDish);

        if(Objects.isNull(menuDish.getIdMenuDish())){
            logger.error(" :: Error al guardar Menu Dish ::");
            throw new MenuException(HttpStatus.CONFLICT, EnumNivelErrorApi.SERVICIO, EnumMensajeApi.MOOIAPI00);
        }

        logger.info(" :: Menu Dish save successfully ::");
        return MenuResponse.builder()
                            .id(BigInteger.valueOf(menuDish.getIdMenuDish()))
                            .title(menuDish.getMenuDishDetalles().stream().findFirst().get().getTitleMenuDish())
                            .descripcion(menuDish.getMenuDishDetalles().stream().findFirst().get().getDescriptionMenuDish())
                            .build();
    }

    /**
     *
     * @param menuRequest
     * @param menuDish
     * @return
     */
    private MenuDishDetail createMenuDetail(MenuRequest menuRequest, MenuDish menuDish) throws  MenuException {
        logger.info(":: Update Menu Detail :: {}", menuRequest.toString());
        DateTimeFormatter TIME_FORMATTER = DateTimeFormatter.ofPattern("HH:mm");
        MenuDetailDto detail = menuRequest.getMenuDetailDto();

        if(Objects.isNull(detail)){
            logger.error(":: Error create Menu Detail ::{}", detail.toString());
            throw new MenuException(HttpStatus.CONFLICT, EnumNivelErrorApi.SERVICIO, EnumMensajeApi.MOOIAPI01);
        }

        LocalTime startTime = LocalTime.parse(detail.getStartTime(), TIME_FORMATTER);
        LocalTime endTime = LocalTime.parse(detail.getEndTime(), TIME_FORMATTER);

        return new MenuDishDetail(
                                    detail.getTitle(),
                                    detail.getDescripcion(),
                                    detail.getIsProgramation(),
                                    detail.getScheduleDate(),
                                    detail.getPrice(),
                                    startTime,
                                    endTime,
                                    detail.getPreparationTime(),
                                    detail.getNumberPeople(),
                                    detail.getNumberCalories(),
                                    menuDish
                                );
    }

    /**
     *
     * @param menuRequest
     * @param menuDishDetalle
     * @return
     * @throws MenuException
     */
    private List<MenuDishConfigDay> createMenuConfigDay(MenuRequest menuRequest, MenuDishDetail menuDishDetalle) throws MenuException {
        logger.info(":: Creando ExperienceConfigImage ::");
        List<MenuDishConfigDay> experienceConfigDays = menuRequest.getMenuDetailDto().getMenuConfigDayDto()
                .stream()
                .map(experiencesConfigDayDto -> {
                    return new MenuDishConfigDay(
                            experiencesConfigDayDto.getIdConfigDay().longValue(),
                            true,
                            DateHelper.crearDate(),
                            menuDishDetalle
                    );
                }).collect(Collectors.toList());

        return experienceConfigDays;
    }

    /**
     *
     * @param menuRequest
     * @param menuDishDetalle
     * @return
     * @throws MenuException
     */
    private List<MenuDishTrTypeCat> createMenuTypeCat(MenuRequest menuRequest, MenuDishDetail menuDishDetalle) throws MenuException {
        logger.info(":: Creando MenuTypeCat ::");

        List<MenuDishTrTypeCat> menuDishTrTypeCat = menuRequest.getMenuDetailDto().getMenuConfigIngredients()
                                                                                    .stream()
                                                                                    .map(menuTypeCatDto -> {

                                                                                        MenuDishTypeCategories menuDishTypeCategories = new MenuDishTypeCategories(
                                                                                                menuRequest.getMenuDetailDto().getIdTypeDish().longValue()
                                                                                        );

                                                                                        MenuDishTypeCategoriesDet menuDishTypeCategoriesDet = new MenuDishTypeCategoriesDet(
                                                                                                menuRequest.getMenuDetailDto().getIdTypeDishCategory().longValue()
                                                                                        );
                                                                                        MenuDishTypeIngredients menuDishTypeIngredients = new MenuDishTypeIngredients(
                                                                                                menuTypeCatDto.getId().longValue()
                                                                                        );

                                                                                        return new MenuDishTrTypeCat(menuDishTypeCategoriesDet,
                                                                                                                    menuDishTypeCategories,
                                                                                                                    menuDishDetalle,
                                                                                                                    menuDishTypeIngredients,
                                                                                                                    true,
                                                                                                                    DateHelper.crearDate()
                                                                                        );

                                                                                    }).collect(Collectors.toList());
        logger.info(":: Creción de platillos {}::", menuDishTrTypeCat);
        return menuDishTrTypeCat;
    }


    /**
     *
     * @param idBranch
     * @return
     * @throws MenuException
     */
    public List<MenuAllResponse> selectMenuAll(BigInteger idBusiness) throws MenuException {
        logger.info(":: Select Menu All ::{}", idBusiness);
        try {
            List<MenuDishDto> menusDish = menuRepository.getMenuDishAll(idBusiness);

            List<MenuAllResponse> reponse = menusDish.stream()
                                                    .map( menu -> {
                                                        logger.info(":: Select menu disch dto:: {}", menusDish.toString());
                                                        MenuConfigIngredients ingredientes = getIngredientsMenu(BigInteger.valueOf(menu.getIdMenuDishDetail()));
                                                        List<MenuDishBranchDto> menuDishBranchDto = menuRepository.getMenuConfigBranch(BigInteger.valueOf(menu.getIdMenuDish()));

                                                        return MenuAllResponse.menuAllResponse()
                                                                                    .idMenuDish(BigInteger.valueOf(menu.getIdMenuDish()))
                                                                                    .idBusiness(BigInteger.valueOf(menu.getIdBusiness()))
                                                                                    .idStatus(BigInteger.valueOf(menu.getIdStatus()))
                                                                                    .status(menu.getStatus())
                                                                                    .idMenuDishDetail(BigInteger.valueOf(menu.getIdMenuDishDetail()))
                                                                                    .titleMenuDish(menu.getTitleMenuDish())
                                                                                    .descMenuDish(menu.getDescMenuDish())
                                                                                    .indSchedule(menu.getIndSchedule())
                                                                                    .scheduleDate(menu.getScheduleDate())
                                                                                    .price(menu.getPrice())
                                                                                    .startTime(menu.getStartTime())
                                                                                    .endTime(menu.getEndTime())
                                                                                    .preparationTime(menu.getPreparationTime())
                                                                                    .numberPeople(menu.getNumberPeople())
                                                                                    .calories(menu.getCalories())
                                                                                    .menuConfigIngredients(ingredientes)
                                                                                    .menuDishBranchDto(menuDishBranchDto)
                                                                                    .build();
                                                    }).collect(Collectors.toList());

            logger.info(":: Select by id Menu Dish:: {}", reponse.toString());
            return reponse;
        } catch (Exception e) {
            logger.error(":: Error select By Key Menu Dish ::{}", idBusiness);
            throw new MenuException(HttpStatus.CONFLICT, EnumNivelErrorApi.SERVICIO, EnumMensajeApi.MOOIAPI03);
        }
    }

    private MenuConfigIngredients getIngredientsMenu(BigInteger idMenuDishDetail){
        logger.info(":: Select Ingredients Menu :: {}", idMenuDishDetail);
        List<MenuDishTrDto> menuDishTrDto = menuRepository.getConfigMenuDish(idMenuDishDetail);
        logger.info(":: Select Ingredients Menu :: {}", menuDishTrDto.toString());

        List<DishConfigDayDto> configDays = menuRepository.getDishConfigDay(idMenuDishDetail);
        logger.info(":: Select Ingredients Menu :: {}", configDays.toString());

        MenuConfigIngredients ingredientes = menuDishTrDto.stream()
                                                            .collect(Collectors.groupingBy(men -> MenuDishTrKeyDto.builder()
                                                                    .idTypeCategories(men.getIdTypeCategories())
                                                                    .descTypeCategories(men.getDescTypeCategories())
                                                                    .build()))
                                                            .entrySet()
                                                            .stream()
                                                            .map(key -> {

                                                                List<MenuDishIngredientsDto> ingredients =  key.getValue().stream()
                                                                                                                        .map( kmt->{
                                                                                                                            return MenuDishIngredientsDto.builder()
                                                                                                                                    .id(BigInteger.valueOf(kmt.getIdTypeIngredients()))
                                                                                                                                    .desIngredient(kmt.getDescTypeIngredients())
                                                                                                                                    .build();
                                                                                                                        }).collect(Collectors.toList());

                                                                return MenuConfigIngredients.builder()
                                                                                            .idCategory(BigInteger.valueOf(key.getKey().getIdTypeCategories()))
                                                                                            .descriptionCategories(key.getKey().getDescTypeCategories())
                                                                                            .idCategoryDetail(BigInteger.valueOf(key.getValue().stream()
                                                                                                    .findFirst()
                                                                                                    .get()
                                                                                                    .getIdTypeCategoriesDet()))
                                                                                            .descriptionCategoryDetail(key.getValue().stream()
                                                                                                    .findFirst()
                                                                                                    .get()
                                                                                                    .getDescTypeCategoriesDet())
                                                                                            .ingredients(ingredients)
                                                                                            .configDays(configDays)
                                                                                            .build();
                                                            }).collect(Collectors.collectingAndThen(
                                                                    Collectors.toList(),
                                                                    list -> list.isEmpty() ? null : list.get(0)
                                                            ));

        logger.info(" :: Created Object Ingredients:: {}", ingredientes.toString());
        return ingredientes;
    }



    /**
     * Gets a list of dish catalog categories.
     * @return A list of dish catalog categories.
     * @throws MenuException If there is an error while retrieving the list.
     */
    public List<DishCatalogCategoriesDto> getDishCatalogCategories() throws MenuException {
        logger.info(":: Select Categories ::");
        try {
            List<DishCatalogCategoriesDto> catalogCategories =menuRepository.getDishCatalogCategories();
            if(Utils.isEmpty(catalogCategories)){
                logger.error(":: Error select By Key Menu Dish Categories ::");
                throw new MenuException(HttpStatus.CONFLICT, EnumNivelErrorApi.SERVICIO, EnumMensajeApi.MOOIAPI09);
            }
            return catalogCategories;
        } catch (Exception e) {
            logger.error(":: Error select By Key Menu Dish Categories ::{}", e.getMessage());
            throw e;
        }
    }

    /**
     * Gets a list of dish catalog categories detail.
     * @return A list of dish catalog categories detail.
     * @throws MenuException If there is an error while retrieving the list.
     */
    public List<DishCatalogCategoriesDetDto> getDishCatalogCategoriesDet() throws MenuException {
        logger.info(":: Select Categories Detail ::");
        try {
            List<DishCatalogCategoriesDetDto> catalogCategoriesDetDtos = menuRepository.getDishCatalogCategoriesDet();
            if(Utils.isEmpty(catalogCategoriesDetDtos)){
                logger.error(":: Error select By Key Menu Dish Detail ::");
                throw new MenuException(HttpStatus.CONFLICT, EnumNivelErrorApi.SERVICIO, EnumMensajeApi.MOOIAPI09);
            }
            return catalogCategoriesDetDtos;
        } catch (Exception e) {
            logger.error(":: Error select By Key Menu Dish Detail ::{}", e.getMessage());
            throw e;
        }
    }

    /**
     * Retrieves a list of dish catalog ingredients.
     *
     * @return A list of dish catalog ingredients.
     * @throws MenuException If there is an error while retrieving the list.
     */
    public List<DishCatalogIngredientsDto> getDishCatalogIngredients() throws MenuException {
        logger.info(":: Select Ingredients ::");
        try {
            List<DishCatalogIngredientsDto> catalogIngredientsDtos = menuRepository.getDishCatalogIngredients();
            if(Utils.isEmpty(catalogIngredientsDtos)){
                logger.error(":: Error select By Key Menu Dish Ingredients ::");
                throw new MenuException(HttpStatus.CONFLICT, EnumNivelErrorApi.SERVICIO, EnumMensajeApi.MOOIAPI09);
            }
            return menuRepository.getDishCatalogIngredients();
        } catch (Exception e) {
            logger.error(":: Error select By Key Menu Dish Ingredients::{}", e.getMessage());
            throw e;
        }
    }

    /**
     * Actualiza un menu seg n el id proporcionado.
     *
     * @param menuRequest objeto con informaci n para actualizar el menu
     * @return objeto con la informaci n del menu actualizado
     * @throws MenuException si ocurre un error al actualizar el menu
     */
    @Transactional
    public MenuResponse updateMenuDish(MenuRequest menuRequest) throws MenuException {
        logger.info(":: Update Menu Dish :: {}", menuRequest.toString());
        try {
            BigInteger rows  = BigInteger.valueOf(menuRepository.updateMenuDish(menuRequest.getId(), BigInteger.valueOf(menuRequest.getIdStatus())));

            if(rows.compareTo(BigInteger.ZERO) == BigInteger.ZERO.intValue()) {
                logger.error(":: Error update By Key Menu Dish ::{}", menuRequest.toString());
                throw new MenuException(HttpStatus.CONFLICT, EnumNivelErrorApi.SERVICIO, EnumMensajeApi.MOOIAPI04);
            }
            return MenuResponse.builder()
                                .id(menuRequest.getId())
                                .build();

        } catch (Exception e) {
            logger.error(":: Error update By Key Menu Dish Exception ::{}", e.getMessage());
            throw e;
        }
    }

    /**
     * Deletes a menu dish based on the id provided.
     * @param idMenuDish The id of the menu dish to delete.
     * @return The id of the menu dish deleted.
     * @throws MenuException If the deletion fails or an exception occurs.
     */
    @Transactional
    public MenuResponse deleteMenuDish(BigInteger idMenuDish) throws MenuException {
        logger.info(":: Delete Menu Dish ::");
        try {
            BigInteger rows  = BigInteger.valueOf(menuRepository.deleteMenuDish(idMenuDish));

            if(rows.compareTo(BigInteger.ZERO) == BigInteger.ZERO.intValue()) {
                logger.error(":: Error delete By Key Menu Dish ::{}", idMenuDish);
                throw new MenuException(HttpStatus.CONFLICT, EnumNivelErrorApi.SERVICIO, EnumMensajeApi.MOOIAPI05);
            }
            return MenuResponse.builder()
                                .id(idMenuDish)
                                .build();
        } catch (Exception e) {
            logger.error(":: Error delete By Key Menu Dish Exception ::{}", e.getMessage());
            throw e;
        }
    }

    /**
     * This method is used to get all config days
     * @return list of DishCatalogConfigDayDto
     * @throws MenuException
     */
    public List<DishCatalogConfigDayDto> getConfigDayAll() throws MenuException {
        logger.info(":: Select Config Day ::");
        try {
            List<DishCatalogConfigDayDto> configDayAll = menuRepository.getConfigDayAll();

            if(Utils.isEmpty(configDayAll)){
                logger.error(":: Error select By Key Menu Dish Config Day ::{}");
                throw new MenuException(HttpStatus.CONFLICT, EnumNivelErrorApi.SERVICIO, EnumMensajeApi.MOOIAPI09);
            }
            return configDayAll;
        } catch (Exception e) {
            logger.error(":: Error select By Key Menu Dish Config Day ::{}", e.getMessage());
            throw e;
        }
    }

    /**
     * Updates a menu dish detail based on the id provided.
     * @param menuRequest The menu dish detail to update.
     * @return The id of the menu dish detail updated.
     * @throws MenuException If the update fails or an exception occurs.
     */
    @Transactional
    public MenuResponse updateMenuDishDetail(MenuRequest menuRequest) throws MenuException {
        logger.info(":: Update Menu Dish Detail :: {}", menuRequest.toString());
        DateTimeFormatter TIME_FORMATTER = DateTimeFormatter.ofPattern("HH:mm");

        LocalTime startTime = LocalTime.parse(menuRequest.getMenuDetailDto().getStartTime(), TIME_FORMATTER);
        LocalTime endTime = LocalTime.parse(menuRequest.getMenuDetailDto().getEndTime(), TIME_FORMATTER);
        try {
            menuRequest.setIdStatus(menuRequest.getMenuDetailDto().getIsProgramation()?2:1);
            logger.info(":: Update Menus Dish ::{}", menuRequest.toString());
            menuRepository.updateDish(menuRequest);

            if(!menuRequest.getMenuDetailDto().getIsProgramation()){
                menuRequest.getMenuDetailDto().setScheduleDate(null);
            }

            menuRepository.updateDishDetail(menuRequest,startTime,endTime);

            if(!Utils.isEmpty(menuRequest.getMenuDetailDto().getMenuConfigDayDto())){
                logger.info(":: Inactive Menu Config Day :: {}", menuRequest.getMenuDetailDto().getId());
                menuRepository.updateDishConfigDay(menuRequest.getMenuDetailDto().getId());

                logger.info(":: Update Menu Config Day ::");
                menuRequest.getMenuDetailDto().getMenuConfigDayDto().stream().forEach( cfndy->{
                    menuRepository.insertMenuConfigDay(cfndy.getIdConfigDay(),menuRequest.getMenuDetailDto().getId());
                    logger.info(":: Finish Menu Config Day :: {}", menuRequest.getMenuDetailDto().getId());
                });
            }


            if(!Utils.isEmpty(menuRequest.getMenuDishBranch())){
                logger.info(":: Inactive Menu Dish Branch :: {}", menuRequest.getMenuDetailDto().getId());
                menuRepository.deleteMenuConfigBranch(menuRequest.getId());

                logger.info(":: Update Menu Dish Branch ::");
                menuRequest.getMenuDishBranch().stream().forEach( menuDish->{
                    menuRepository.insertMenuConfigBranch(menuDish);
                    logger.info(":: Finish Menu Dish Branch :: {}", menuRequest.getMenuDetailDto().getId());
                });
            }

            logger.info(":: Finish Update Menu Dish :: {}", menuRequest.getId());
            return MenuResponse.builder()
                                .id(menuRequest.getId())
                                .title(menuRequest.getTitle())
                                .descripcion(menuRequest.getDescripcion())
                                .build();
        } catch (Exception e) {
            logger.error(":: Error update By Key Menu Dish Detail Exception ::{}", e.getMessage());
            throw new MenuException(HttpStatus.CONFLICT, EnumNivelErrorApi.SERVICIO, EnumMensajeApi.MOOIAPI04);
        }
    }
}
