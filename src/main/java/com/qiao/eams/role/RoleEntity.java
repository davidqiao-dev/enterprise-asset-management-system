package com.qiao.eams.role;

import com.qiao.eams.common.entity.BaseEntity;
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
        name = "roles",
        uniqueConstraints = {
                @UniqueConstraint(
                        name = "uk_roles_name",
                        columnNames = "name"
                )
        }
)
public class RoleEntity
        extends BaseEntity {


    @Column(
            nullable = false,
            length = 50
    )
    private String name;

    @Column(
            length = 255
    )
    private String description;

    @OneToMany(
            mappedBy = "role"
    )
    private Set<UserRoleEntity> userRoles;
}
