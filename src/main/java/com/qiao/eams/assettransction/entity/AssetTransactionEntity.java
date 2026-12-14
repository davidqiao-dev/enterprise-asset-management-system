package com.qiao.eams.assettransction.entity;

import com.qiao.eams.asset.entity.AssetEntity;
import com.qiao.eams.asset.entity.AssetStatus;
import com.qiao.eams.common.entity.BaseEntity;
import com.qiao.eams.user.entity.UserEntity;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.SuperBuilder;

import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
@SuperBuilder

@Entity
@Table(
        name = "asset_transactions",
        indexes = {
                @Index(
                        name = "idx_tx_asset",
                        columnList = "asset_id"
                ),
                @Index(
                        name = "idx_tx_user",
                        columnList = "user_id"
                ),
                @Index(
                        name = "idx_tx_type",
                        columnList = "transaction_type"
                ),
                @Index(
                        name = "idx_tx_time",
                        columnList = "transaction_time"
                )
        }

)
public class AssetTransactionEntity
        extends BaseEntity {

    @ManyToOne(
            fetch = FetchType.LAZY,
            optional = false
    )
    @JoinColumn(
            name = "asset_id",
            nullable = false
    )
    private AssetEntity asset;

    @ManyToOne(
            fetch = FetchType.LAZY
    )
    @JoinColumn(
            name = "user_id"
    )
    private UserEntity assignee;

    @Enumerated(
            EnumType.STRING
    )
    @Column(
            name = "transaction_type",
            nullable = false,
            length = 30
    )
    private TransactionType transactionType;

    @Enumerated(
            EnumType.STRING
    )
    @Column(
            name = "from_status",
            nullable = false
    )
    private AssetStatus fromStatus;

    @Enumerated(
            EnumType.STRING
    )
    @Column(
            name = "to_status",
            nullable = false,
            length = 30
    )
    private AssetStatus toStatus;

    @Column(
            length = 200
    )
    private String purpose;
    @Column(
            length = 500
    )
    private String remark;

    @Column(
            nullable = false,
            updatable = false
    )
    private LocalDateTime transactionTime;

    @PrePersist
    void prePersist() {
        transactionTime = LocalDateTime.now();
    }
}
