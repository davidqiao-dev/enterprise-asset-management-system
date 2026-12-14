package com.qiao.eams.asset.dto;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.math.BigDecimal;
import java.time.LocalDate;

public record AssetUpdateRequest(
        @NotBlank
        String assetName,
        @NotNull
        Long categroyId,
        Long departmentId,
        String brand,
        String model,
        String serialNumber,
        LocalDate purchaseDate,
        @DecimalMin("0.00")
        BigDecimal purchaseCost,
        String location,
        String remark
) {
}
