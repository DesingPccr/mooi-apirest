package com.mooi.service.security.repository;

import com.mooi.service.security.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.Optional;
import java.util.UUID;

public interface UserRepository extends JpaRepository<User, UUID> {
    @Query("""
    SELECT u FROM User u
    JOIN FETCH u.profile
    JOIN FETCH u.userRoles ur
    JOIN FETCH ur.role r
    JOIN FETCH r.permissions
    WHERE u.email = :email
    """)
    Optional<User> findByEmailWithRolesAndPermissions(String email);

    @Query("""
    SELECT u FROM User u
    JOIN FETCH u.profile
    JOIN FETCH u.userRoles ur
    JOIN FETCH ur.role r
    JOIN FETCH r.permissions
    WHERE u.email = :email
        AND u.profile.identityDocument = :identityDocument
""")
    Optional<User> findByEmailAndIdentity(@Param("email") String email,
                                                @Param("identityDocument") String identityDocument);
}
