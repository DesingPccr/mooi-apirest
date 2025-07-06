package com.mooi.service.catalog.repository.ui;

import com.mooi.service.catalog.dto.ui.MenuDto;
import com.mooi.service.catalog.model.ui.Menu;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.UUID;

@Repository
public interface MenuRepository extends JpaRepository<Menu, Long> {
    @Query("SELECT MenuDto(m.id, m.name, m.description, m.link, m.icon, m.parentId, m.menuOrder, m.status, m.guid, m.permissions) FROM Menu m")
    List<MenuDto> findAllPrivate();

    Menu findByGuid(UUID guid);


}
