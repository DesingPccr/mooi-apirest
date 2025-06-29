package com.mooi.service.security.model;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.io.Serializable;
import java.util.Objects;

@Embeddable
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class UserRoleId implements Serializable {

    @Column(name = "user_id")
    private Long userId;

    @Column(name = "role_id")
    private Long roleId;

    // equals() y hashCode() bien implementados
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof UserRoleId)) return false;
        UserRoleId that = (UserRoleId) o;
        return Objects.equals(userId, that.userId) && Objects.equals(roleId, that.roleId);
    }

    @Override
    public int hashCode() {
        return Objects.hash(userId, roleId);
    }
}


//public class UserRoleId implements Serializable {
//    private Long userId;
//    private Long roleId;
//
//    public UserRoleId() {}
//
//    public UserRoleId(Long userId, Long roleId) {
//        this.userId = userId;
//        this.roleId = roleId;
//    }
//
//    @Override
//    public boolean equals(Object o) {
//        if (this == o) return true;
//        if (!(o instanceof UserRoleId that)) return false;
//        return userId.equals(that.userId) && roleId.equals(that.roleId);
//    }
//
//    @Override
//    public int hashCode() {
//        return Objects.hash(userId, roleId);
//    }
//}
