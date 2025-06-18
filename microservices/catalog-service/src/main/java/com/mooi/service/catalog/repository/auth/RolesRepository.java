package com.mooi.service.catalog.repository.auth;

import com.mooi.service.catalog.dto.auth.RoleDto;
import com.mooi.service.catalog.model.auth.Role;
import com.mooi.service.catalog.model.ui.Menu;
import com.mooi.shared.enums.StatusEnum;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Repository
public interface RolesRepository extends JpaRepository<Role, Long> {

    @Query("SELECT RolesDto(r.id, r.name, r.description, r.createdAt, r.status, r.guid, r.permissions) FROM Role r")
    List<RoleDto> findAllPrivate();

    @Query(
            value = "SELECT * FROM auth.roles r WHERE r.status = CAST(:status AS shared.status_enum)",
            nativeQuery = true
    )
    List<Role> findByStatus(String status);

    @Query("SELECT r FROM Role r WHERE r.name = :name")
    Optional<Role> findByName(String name);

    Role findByGuid(UUID guid);



    /**
     * Método para eliminar lógicamente un rol.
     * Cambia el estado del rol a DELETED en lugar de eliminarlo físicamente de la base de datos.
     *
     * @param id El ID del rol a eliminar lógicamente.
     */
//    @Transactional
//    @Modifying
//    @Query("UPDATE auth.roles SET status = 'TU_VALOR'::shared.status_enum WHERE id = ?;")
//    void deleteLogical(@Param("id") Long id, @Param("status") StatusEnum status);


}
