package com.qiao.eams.asset.mapper;

import com.qiao.eams.asset.dto.AssetResponse;
import com.qiao.eams.asset.entity.AssetEntity;

public class AssetMapper {

    public static AssetResponse toResponse(
            AssetEntity asset
    ) {
        return new AssetResponse(
                asset.getId(),
                asset.getAssetCode(),
                asset.getAssetName(),
                asset.getCategory() != null ?
                        asset.getCategory().getName()
                        : null,
                asset.getDepartment() != null ?
                        asset.getDepartment().getName()
                        : null,
                asset.getAssignee() != null ?
                        asset.getAssignee().getUsername()
                        : null,
                asset.getBrand(),
                asset.getModel(),
                asset.getSerialNumber(),
                asset.getPurchaseDate(),
                asset.getPurchaseCost(),
                asset.getStatus().name(),
                asset.getLocation(),
                asset.getRemark()
        );
    }

    private AssetMapper() {

    }
}
