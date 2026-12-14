package com.qiao.eams.asset.repository.specification;

import com.qiao.eams.asset.dto.AssetSearchRequest;
import com.qiao.eams.asset.entity.AssetEntity;
import jakarta.persistence.criteria.Predicate;
import org.springframework.data.jpa.domain.Specification;

import java.util.ArrayList;
import java.util.List;

public final class AssetSpecification {
    public static Specification<AssetEntity> search(
            AssetSearchRequest request
    ) {
        return (root, query, cb) -> {
            List<Predicate> predicates = new ArrayList<>();

            if (request.assetCode() != null
                    && !request.assetCode().isBlank()) {

                predicates.add(
                        cb.like(
                                cb.lower(
                                        root.get(
                                                "assetCode"
                                        )

                                )
                                ,
                                "%"
                                        + request.assetCode().toLowerCase()
                                        + "%"
                        )
                );
            }

            if (request.assetName() != null
                    && !request.assetName().isBlank()) {

                predicates.add(

                        cb.like(
                                cb.lower(
                                        root.get("assetName")
                                )
                                ,
                                "%"
                                        + request.assetName().toLowerCase()
                                        + "%"
                        )
                );
            }

            return cb.and(predicates.toArray(Predicate[]::new));

        };
    }

    private AssetSpecification() {
    }
}
