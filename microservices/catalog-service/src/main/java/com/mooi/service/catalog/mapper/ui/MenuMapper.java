package com.mooi.service.catalog.mapper.ui;

import com.mooi.service.catalog.dto.ui.MenuDto;
import com.mooi.service.catalog.dto.ui.MenuRequest;
import com.mooi.service.catalog.model.ui.Menu;
import com.mooi.shared.constants.StatusConstants;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.stream.Collectors;

@Component
public class MenuMapper {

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
        dto.setGuid(menu.getGuid());
//        dto.setPermissions(menu.getPermissions());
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
        menu.setStatus(dto.getStatus() != null ? dto.getStatus() : StatusConstants.ACTIVE);
        return menu;
    }

    public void updateEntityFromDto(MenuRequest request, Menu entity) {
        if (request.getName() != null) entity.setName(request.getName());
        if (request.getDescription() != null) entity.setDescription(request.getDescription());
        if (request.getLink() != null) entity.setLink(request.getLink());
        if (request.getIcon() != null) entity.setIcon(request.getIcon());
        if (request.getParentId() != null) entity.setParentId(request.getParentId());
        if (request.getMenuOrder() != null) entity.setMenuOrder(request.getMenuOrder());
        if(request.getStatus() != null) entity.setStatus(request.getStatus());
    }

    public void deleteEntity(MenuDto dto) {
        dto.setStatus(StatusConstants.DELETED);
    }
    
}
