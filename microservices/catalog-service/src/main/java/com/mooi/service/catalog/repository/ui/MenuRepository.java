package com.mooi.service.catalog.repository.ui;

import com.mooi.service.catalog.dto.ui.MenuDto;
import com.mooi.service.catalog.model.ui.Menu;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface MenuRepository extends JpaRepository<Menu, Long> {
    @Query("SELECT MenuDto(m.id, m.name, m.description, m.link, m.icon, m.parentId, m.menuOrder, m.status) FROM Menu m")
    List<MenuDto> findAllPrivate();
}
