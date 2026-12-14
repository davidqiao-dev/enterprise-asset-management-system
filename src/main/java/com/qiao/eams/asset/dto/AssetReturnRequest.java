package com.qiao.eams.asset.dto;

public record AssetReturnRequest(
        Long assetId,
        Long assigneeId,
        String remark
) {
}
