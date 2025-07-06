package com.mooi.service.security.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "user_role", schema = "auth")
@Getter
@Setter
@NoArgsConstructor
public class UserRole {

    @EmbeddedId
    private UserRoleId id;

    @MapsId("userId")
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "user_id")
    private User user;

    @MapsId("roleId")
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "role_id")
    private Role role;

    @Column(name = "is_default", nullable = false)
    private boolean isDefault;
}

//@Entity
//@Table(name = "user_role", schema = "auth")
//@Getter
//@Setter
//public class UserRole {
//
//    @EmbeddedId
//    private UserRoleId id;
//
//    @ManyToOne(fetch = FetchType.LAZY, optional = false)
//    @JoinColumn(name = "user_id", nullable = false)
//    private User user;
//
//    @ManyToOne(fetch = FetchType.LAZY, optional = false)
//    @JoinColumn(name = "role_id", nullable = false)
//    private Role role;
//
//    @Column(name = "is_default", nullable = false)
//    private boolean isDefault;
//}

//    @ManyToOne(fetch = FetchType.LAZY)
//    @MapsId("userId")
//    private User user;
//
//    @ManyToOne(fetch = FetchType.LAZY)
//    @MapsId("roleId")
//    private Role role;
//
//    @Column(name = "is_default", nullable = false)
//    private boolean isDefault;
//
//    public UserRole() { }
//
//    public UserRole(User user, Role role, boolean isDefault) {
//        this.user = user;
//        this.role = role;
//        this.id = new UserRoleId(user.getId(), role.getId());
//        this.isDefault = isDefault;
//    }


//}

