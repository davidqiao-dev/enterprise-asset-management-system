package com.qiao.eams.asset.init;

import com.qiao.eams.asset.entity.AssetEntity;
import com.qiao.eams.asset.entity.AssetStatus;
import com.qiao.eams.asset.repository.AssetRepository;
import com.qiao.eams.assetcategory.entity.AssetCategoryEntity;
import com.qiao.eams.assetcategory.repository.AssetCategoryRepository;
import com.qiao.eams.department.entity.DepartmentEntity;
import com.qiao.eams.department.repository.DepartmentRepository;
import jakarta.annotation.PostConstruct;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.context.annotation.DependsOn;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

@Component
@RequiredArgsConstructor
@Slf4j
@DependsOn({"assetCategoryInitializer", "departmentInitializer"})
public class AssetInitializer {
    private final AssetRepository assetRepository;
    private final AssetCategoryRepository assetCategoryRepository;
    private final DepartmentRepository departmentRepository;

    @PostConstruct
    void init() {
        log.info("AssetInitializer init...");

        initAssets();
    }

    private void initAssets() {

        AssetCategoryEntity laptop = assetCategoryRepository
                .findByName("Laptop")
                .orElseThrow(
                        () -> new RuntimeException("AssetCategory not exist")
                );
        AssetCategoryEntity server = assetCategoryRepository
                .findByName("Server")
                .orElseThrow(
                        () -> new RuntimeException("AssetCategory not exist")
                );

        DepartmentEntity it = departmentRepository.findByName("IT")
                .orElseThrow(
                        () -> new RuntimeException("Department not exist")
                );

        AssetEntity latitude = AssetEntity.builder()
                .assetCode("LT-2026-001")
                .assetName("Dell Latitude 7440")
                .category(laptop)
                .department(it)
                .brand("Dell")
                .model("Latitude 7440")
                .serialNumber("DL74400001")
                .purchaseDate(LocalDate.of(2026, 1, 10))
                .purchaseCost(BigDecimal.valueOf(8999.00))
                .status(AssetStatus.AVAILABLE)
                .location("IT Office")
                .remark("Development laptop")

                .build();

        AssetEntity macBook = AssetEntity.builder()
                .assetCode("LT-2026-002")
                .assetName("MacBook Pro 14")
                .category(laptop)
                .department(it)
                .brand("Apple")
                .model("M4 Pro")
                .serialNumber("MBP140001")
                .purchaseDate(LocalDate.of(2026, 2, 15))
                .purchaseCost(BigDecimal.valueOf(15999.00))
                .status(AssetStatus.AVAILABLE)
                .location("IT Office")
                .remark("Architecture team")
                .build();

        AssetEntity powerEdgeR760 = AssetEntity.builder()
                .assetCode("SV-2026-001")
                .assetName("Dell PowerEdge R760")
                .category(server)
                .department(it)
                .brand("Dell")
                .model("PowerEdge R760")
                .serialNumber("SV7600001")
                .purchaseDate(LocalDate.of(2026, 4, 10))
                .purchaseCost(BigDecimal.valueOf(55000.00))
                .status(AssetStatus.AVAILABLE)
                .location("Server Room")
                .remark("Production server")
                .build();

        List<AssetEntity> assets = List.of(
                latitude,
                macBook,
                powerEdgeR760
        );

        assets.forEach(this::initAsset);

    }

    private void initAsset(AssetEntity asset) {
        if (
                !assetRepository.existsByAssetCode(
                        asset.getAssetCode()
                )
        ) {
            assetRepository.save(asset);
        }
    }
}
