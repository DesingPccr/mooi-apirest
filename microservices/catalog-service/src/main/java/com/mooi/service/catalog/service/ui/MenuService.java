package com.mooi.service.catalog.service.ui;

import com.mooi.service.catalog.dto.ui.MenuDto;
import com.mooi.service.catalog.mapper.ui.MenuMapper;
import com.mooi.service.catalog.model.ui.Menu;
import com.mooi.service.catalog.repository.ui.MenuRepository;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.stereotype.Service;

import java.util.List;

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

    public MenuDto update(Long id, MenuDto dto) {
        Menu menu = menuRepository.findById(id).orElseThrow(() -> new EntityNotFoundException("Menu not found"));
        menuMapper.updateEntityFromDto(dto, menu);
        Menu updated = menuRepository.save(menu);
        return menuMapper.toPrivateDto(updated);
    }

    public void delete(Long id) {
        if (!menuRepository.existsById(id)) {
            throw new EntityNotFoundException("Menu not found");
        }
        Menu menu = menuRepository.findById(id).orElseThrow(() -> new EntityNotFoundException("Menu not found"));
        menuMapper.deleteEntity(menuMapper.toPrivateDto(menu));
        menuRepository.save(menu);
    }
}
