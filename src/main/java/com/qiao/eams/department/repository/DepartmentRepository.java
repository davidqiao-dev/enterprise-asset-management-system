package com.qiao.eams.department.repository;

import com.qiao.eams.department.entity.DepartmentEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface DepartmentRepository
        extends JpaRepository<DepartmentEntity, Long> {

    Optional<DepartmentEntity> findByName(String name);

    boolean existsByName(String name);
}
