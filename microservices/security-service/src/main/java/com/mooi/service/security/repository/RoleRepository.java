package com.mooi.service.security.repository;

import com.mooi.service.security.model.Role;
import org.springframework.data.jpa.repository.JpaRepository;

public interface RoleRepository  extends JpaRepository<Role, Long> {
}
