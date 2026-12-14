package com.qiao.eams.assetcategory.entity;

import com.qiao.eams.common.entity.BaseEntity;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import jakarta.persistence.UniqueConstraint;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.SuperBuilder;


@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@SuperBuilder

@Entity
@Table(
        name = "asset_categories",
        uniqueConstraints = {
                @UniqueConstraint(
                        name = "uk_asset_category_name",
                        columnNames = "name"
                )
        }
)
public class AssetCategoryEntity
        extends BaseEntity {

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
