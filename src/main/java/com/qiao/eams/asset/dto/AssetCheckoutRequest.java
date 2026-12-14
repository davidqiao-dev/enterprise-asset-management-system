package com.qiao.eams.asset.dto;

public record AssetCheckoutRequest(
        Long assetId,
        Long assigneeId,
        String purpose,
        String remark
) {
}
