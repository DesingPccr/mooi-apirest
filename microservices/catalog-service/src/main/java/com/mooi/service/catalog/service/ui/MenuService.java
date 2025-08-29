package com.mooi.service.catalog.service.ui;

import com.mooi.service.catalog.dto.ui.MenuDto;
import com.mooi.service.catalog.dto.ui.MenuRequest;
import com.mooi.service.catalog.mapper.ui.MenuMapper;
import com.mooi.service.catalog.model.ui.Menu;
import com.mooi.service.catalog.repository.ui.MenuRepository;
import com.mooi.shared.constants.StatusConstants;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
public class MenuService {
    private final MenuRepository menuRepository;
    private final MenuMapper menuMapper;

    public MenuService(MenuRepository menuRepository, MenuMapper menuMapper) {
        this.menuRepository = menuRepository;
        this.menuMapper = menuMapper;
    }

    public List<MenuDto> getPrivate() {
        return menuMapper.toPrivateDtoList(menuRepository.findAll());
    }

    public MenuDto create(MenuDto dto) {
        Menu entity = menuMapper.toEntity(dto);
        Menu saved = menuRepository.save(entity);
        return menuMapper.toPrivateDto(saved);
    }

    public void update(UUID guid, MenuRequest request) {
        Menu menu = menuRepository.findByGuid(guid);
        if (menu == null) {
            throw new EntityNotFoundException("Menu not found with guid: " + guid);
        }
        menuMapper.updateEntityFromDto(request, menu);
        Menu updated = menuRepository.save(menu);
        menuMapper.toPrivateDto(updated);
    }

    public void delete(Long id) {
        Menu menu = menuRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Menu not found"));
        menu.setStatus(StatusConstants.DELETED); 
        menuRepository.save(menu);
    }
}
