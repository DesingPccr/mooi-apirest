package com.mooi.service.security.security;

import com.mooi.service.security.model.Permission;
import com.mooi.service.security.model.Role;
import com.mooi.service.security.model.User;
import com.mooi.service.security.model.UserRole;
import lombok.Getter;
import org.slf4j.Logger;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import java.util.*;

public class CustomUserDetails implements UserDetails {

    Logger logger = org.slf4j.LoggerFactory.getLogger(CustomUserDetails.class);

    @Getter
    private final User user;

    public CustomUserDetails(User user) {
        this.user = user;

    }

    @Override
    public Collection<? extends GrantedAuthority> getAuthorities() {
        Set<GrantedAuthority> authorities = new HashSet<>();

        Optional<UserRole> defaultUserRole = user.getUserRoles().stream()
                .filter(UserRole::isDefault)
                .findFirst();

        if (defaultUserRole.isPresent()) {
            Role role = defaultUserRole.get().getRole();
            logger.info("Role: {}", role.getName());

            // Agregar el rol como autoridad (opcional, pero común en Spring)
            authorities.add(new SimpleGrantedAuthority("ROLE_" + role.getName()));

            // Agregar los permisos del rol
//            for (Permission permission : role.getPermissions()) {
//                authorities.add(new SimpleGrantedAuthority(permission.getName()));
//            }
        }

        return authorities;
    }

    public String getEmail() {
        return  user.getEmail();
    }

    @Override
    public String getPassword() {
        return user.getPassword();
    }

    @Override
    public String getUsername() {
        return user.getUsername(); // o getEmail() si ese es tu identificador
    }

    @Override
    public boolean isAccountNonExpired() {
        return true; // puedes cambiar según tu lógica
    }

    @Override
    public boolean isAccountNonLocked() {
        return true;
    }

    @Override
    public boolean isCredentialsNonExpired() {
        return true;
    }

    @Override
    public boolean isEnabled() {
        return true;
    }
}