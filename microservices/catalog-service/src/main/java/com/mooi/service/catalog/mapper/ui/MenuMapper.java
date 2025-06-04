package com.mooi.service.catalog.mapper.ui;

import com.mooi.service.catalog.dto.auth.RoleDto;
import com.mooi.service.catalog.dto.ui.MenuDto;
import com.mooi.service.catalog.model.auth.Role;
import com.mooi.service.catalog.model.ui.Menu;
import com.mooi.shared.enums.StatusEnum;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.stream.Collectors;

@Component
public class MenuMapper {
//    public MenuDto toPublicDto(Menu menu) {
//        MenuDto dto = new MenuDto();
//        dto.setId(menu.getId());
//        dto.setName(menu.getName());
//        dto.setDescription(menu.getDescription());
//        return dto;
//    }

//    public List<MenuDto> toPublicDtoList(List<Menu> Menu) {
//        return Menu.stream().map(this::toPublicDto).collect(Collectors.toList());
//    }

    public MenuDto toPrivateDto(Menu menu) {
        MenuDto dto = new MenuDto();
        dto.setId(menu.getId());
        dto.setName(menu.getName());
        dto.setDescription(menu.getDescription());
        dto.setLink(menu.getLink());
        dto.setIcon(menu.getIcon());
        dto.setParentId(menu.getParentId());
        dto.setMenuOrder(menu.getMenuOrder());
        dto.setStatus(menu.getStatus());
        return dto;
    }

    public List<MenuDto> toPrivateDtoList(List<Menu> menu) {
        return menu.stream().map(this::toPrivateDto).collect(Collectors.toList());
    }

    public Menu toEntity(MenuDto dto) {
        Menu menu = new Menu();
        menu.setName(dto.getName());
        menu.setDescription(dto.getDescription());
        menu.setLink(dto.getLink());
        menu.setIcon(dto.getIcon());
        menu.setParentId(dto.getParentId());
        menu.setMenuOrder(dto.getMenuOrder());
        menu.setStatus(StatusEnum.ACTIVE); // Default status, can be changed later
        return menu;
    }

    public void updateEntityFromDto(MenuDto dto, Menu entity) {
        if (dto.getName() != null) entity.setName(dto.getName());
        if (dto.getDescription() != null) entity.setDescription(dto.getDescription());
        if (dto.getLink() != null) entity.setLink(dto.getLink());
        if (dto.getIcon() != null) entity.setIcon(dto.getIcon());
        if (dto.getParentId() != null) entity.setParentId(dto.getParentId());
        if (dto.getMenuOrder() != null) entity.setMenuOrder(dto.getMenuOrder());
//        if(dto.getStatus() != null) entity.setStatus(dto.getStatus());
    }

    public void deleteEntity(MenuDto dto) {
        dto.setStatus(StatusEnum.DELETED);
    }
    
}
