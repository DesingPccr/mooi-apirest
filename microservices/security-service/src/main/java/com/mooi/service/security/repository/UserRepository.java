package com.mooi.service.security.repository;

import com.mooi.service.security.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.lang.NonNull;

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

//    @Query("SELECT u FROM User u LEFT JOIN FETCH u.role WHERE u.username = :username")
//    Optional<User> findByUsername(String username);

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

//    @Query("SELECT u FROM User u JOIN u.profile p WHERE u.role.id = :roleId AND p.id = :profileId")
//    Optional<User> findByRoleAndProfile(Long roleId, UUID profileId);
}
