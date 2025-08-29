package com.mooi.service.security.service;

import com.mooi.service.security.model.User;
import com.mooi.service.security.repository.UserRepository;
import com.mooi.service.security.security.CustomUserDetails;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;
import org.slf4j.Logger;

@Service
public class CustomUserDetailsService implements UserDetailsService {

//    Logger logger = org.slf4j.LoggerFactory.getLogger(CustomUserDetailsService.class);

    private final UserRepository userRepository; // tu repositorio

    public CustomUserDetailsService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
//        logger.info("Buscando usuario: {}", username);
        User user = userRepository.findByEmailWithRolesAndPermissions(username)
                .orElseThrow(() -> new UsernameNotFoundException("Usuario no encontrado---"));
//        System.out.println("User role: " + user.getRoles().getName());
//        logger.info("Usuario logeado: {}", user.getUsername());
//        logger.info("Usuario encontrado: {}", user);

        return new CustomUserDetails(user);
    }
}

