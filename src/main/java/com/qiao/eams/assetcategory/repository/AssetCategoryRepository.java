package com.qiao.eams.assetcategory.repository;

import com.qiao.eams.assetcategory.entity.AssetCategoryEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface AssetCategoryRepository
        extends JpaRepository<AssetCategoryEntity, Long> {

    Optional<AssetCategoryEntity> findByName(String name);

    boolean existsByName(String name);
}
