package com.qiao.eams.department.entity;

import com.qiao.eams.common.entity.BaseAuditEntity;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import jakarta.persistence.UniqueConstraint;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.SuperBuilder;

@Getter
@Setter
@NoArgsConstructor
@SuperBuilder
@Entity
@Table(
        name = "departments",
        uniqueConstraints = {
                @UniqueConstraint(
                        name = "uk_department_name",
                        columnNames = "name"
                )
        }
)
public class DepartmentEntity
        extends BaseAuditEntity {


    @Column(
            nullable = false,
            length = 100
    )
    private String name;

    @Column(
            length = 255
    )
    private String description;

}
