package com.qiao.eams.department.init;

import com.qiao.eams.department.entity.DepartmentEntity;
import com.qiao.eams.department.repository.DepartmentRepository;
import jakarta.annotation.PostConstruct;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
@RequiredArgsConstructor
@Slf4j
public class DepartmentInitializer {
    private final DepartmentRepository repository;

    @PostConstruct
    void init() {
        log.info("department initializer init");
        initDepartments();
    }

    private void initDepartments() {
        List<String> departments = List.of("IT", "Finance", "HR");
        departments.forEach(
                this::initDepartment
        );
    }

    private void initDepartment(String department) {
        if (!repository.existsByName(department)) {
            repository.save(
                    DepartmentEntity
                            .builder()
                            .name(department)
                            .build()
            );
        }

    }
}
