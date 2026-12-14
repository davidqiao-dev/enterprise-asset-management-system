package com.qiao.eams.assetcategory.init;

import com.qiao.eams.assetcategory.entity.AssetCategoryEntity;
import com.qiao.eams.assetcategory.repository.AssetCategoryRepository;
import jakarta.annotation.PostConstruct;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
@RequiredArgsConstructor
@Slf4j
public class AssetCategoryInitializer {
    private final AssetCategoryRepository repository;

    @PostConstruct
    void init() {
        log.info("init AssetCategoryInitializer");

        initAssetCategories();

    }

    private void initAssetCategories() {

        List<String> categories = List.of(
                "Laptop",
                "Desktop",
                "Monitor",
                "Printer",
                "Server"
        );

        categories.forEach(this::initAssetCategory);
    }

    private void initAssetCategory(String category) {
        if (!repository.existsByName(category)) {
            repository.save(
                    AssetCategoryEntity.builder()
                            .name(category)
                            .build()
            );
        }
    }
}
