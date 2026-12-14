package com.qiao.eams.asset.dto;

import com.qiao.eams.asset.entity.AssetStatus;

public record AssetSearchRequest(
        String assetCode,
        String assetName,
        Long categoryId,
        Long departmentId,
        Long assigneeId,
        AssetStatus status
) {
}
