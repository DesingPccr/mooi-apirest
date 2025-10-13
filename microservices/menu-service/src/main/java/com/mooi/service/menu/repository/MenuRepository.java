package com.mooi.service.menu.repository;

import com.mooi.service.menu.model.MenuDish;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface MenuRepository extends JpaRepository<MenuDish, Long> {

}
