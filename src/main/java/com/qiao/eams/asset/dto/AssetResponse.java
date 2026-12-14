package com.qiao.eams.asset.dto;

import java.math.BigDecimal;
import java.time.LocalDate;

public record AssetResponse(
        Long id,
        String assetCode,
        String assetName,
        String category,
        String department,
        String assignee,
        String brand,
        String model,
        String serialNumber,
        LocalDate purchaseDate,
        BigDecimal purchaseCost,
        String status,
        String location,
        String remark
) {
}
