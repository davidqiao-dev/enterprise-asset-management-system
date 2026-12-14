package com.qiao.eams.user.entity;

import com.qiao.eams.common.entity.BaseAuditEntity;
import com.qiao.eams.department.entity.DepartmentEntity;
import com.qiao.eams.userrole.entity.UserRoleEntity;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.SuperBuilder;

import java.util.Set;

@Getter
@Setter
@NoArgsConstructor
@SuperBuilder
@Entity
@Table(
        name = "users",
        uniqueConstraints = {
                @UniqueConstraint(
                        name = "uk_users_username",
                        columnNames = "username"
                ),
                @UniqueConstraint(
                        name = "uk_users_email",
                        columnNames = "email"
                )
        },
        indexes = {
                @Index(
                        name = "idx_users_username",
                        columnList = "username"
                ),
                @Index(
                        name = "idx_users_email",
                        columnList = "email"
                )
        }
)
public class UserEntity
        extends BaseAuditEntity {


    @Column(
            nullable = false,
            length = 50
    )
    private String username;

    @Column(
            nullable = false,
            length = 255
    )
    private String password;

    @Column(
            nullable = false,
            length = 100
    )
    private String fullName;

    @Column(
            nullable = false,
            length = 255
    )
    private String email;

    @Column(
            nullable = false
    )
    private Boolean enabled;

    @ManyToOne(
            fetch = FetchType.LAZY
    )
    @JoinColumn(
            name = "department_id"
    )
    private DepartmentEntity department;

    @OneToMany(
            mappedBy = "user"
    )
    private Set<UserRoleEntity> userRoles;


}
