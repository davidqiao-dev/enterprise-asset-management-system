package com.qiao.eams.asset.repository;

import com.qiao.eams.asset.entity.AssetEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

import java.util.Optional;

public interface AssetRepository
        extends JpaRepository<AssetEntity, Long>,
        JpaSpecificationExecutor<AssetEntity> {
    Optional<AssetEntity> findByAssetCode(
            String assetCode
    );

    boolean existsByAssetCode(String assetCode);

}
