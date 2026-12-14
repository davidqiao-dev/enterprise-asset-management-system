package com.qiao.eams.asset.entity;

import com.qiao.eams.assetcategory.entity.AssetCategoryEntity;
import com.qiao.eams.assettransction.entity.AssetTransactionEntity;
import com.qiao.eams.common.entity.BaseAuditEntity;
import com.qiao.eams.department.entity.DepartmentEntity;
import com.qiao.eams.user.entity.UserEntity;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.SuperBuilder;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Getter
@Setter
@NoArgsConstructor
@SuperBuilder
@Entity
@Table(
        name = "assets",
        indexes = {
                @Index(
                        name = "idx_asset_code",
                        columnList = "assetCode"
                ),

                @Index(
                        name = "idx_asset_name",
                        columnList = "assetName"
                ),

                @Index(
                        name = "idx_asset_status",
                        columnList = "status"
                )
        }
)
public class AssetEntity
        extends BaseAuditEntity {


    @Column(
            nullable = false,
            unique = true,
            length = 50
    )
    private String assetCode;

    @Column(
            nullable = false,
            length = 255
    )
    private String assetName;


    @ManyToOne(
            fetch = FetchType.LAZY,
            optional = false
    )
    @JoinColumn(
            name = "category_id"
    )
    private AssetCategoryEntity category;

    @ManyToOne(
            fetch = FetchType.LAZY
    )
    @JoinColumn(
            name = "department_id"
    )
    private DepartmentEntity department;

    @Column(
            length = 100
    )
    private String brand;

    @Column(
            length = 100
    )
    private String model;

    @Column(
            length = 100
    )
    private String serialNumber;

    private LocalDate purchaseDate;

    @Column(
            precision = 12,
            scale = 2
    )
    private BigDecimal purchaseCost;


    @Enumerated(
            EnumType.STRING
    )
    @Column(
            nullable = false,
            length = 30
    )
    private AssetStatus status;

    @Column(
            length = 255
    )
    private String location;

    @Column(
            length = 500
    )
    private String remark;


    @PrePersist
    void setAvailable() {

        if (status == null) {
            status = AssetStatus.AVAILABLE;
        }
    }

    @OneToMany(
            mappedBy = "asset"
    )
    private List<AssetTransactionEntity> transactions = new ArrayList<>();

    @ManyToOne(
            fetch = FetchType.LAZY
    )
    @JoinColumn(name = "assignee_id")
    private UserEntity assignee;

}
