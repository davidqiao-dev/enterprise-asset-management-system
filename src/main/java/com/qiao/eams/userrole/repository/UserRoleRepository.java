package com.qiao.eams.userrole.repository;

import com.qiao.eams.userrole.entity.UserRoleEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface UserRoleRepository
        extends JpaRepository<UserRoleEntity, Long> {
    Optional<UserRoleEntity> findByUserIdAndRoleId(Long userId, Long roleId);

    boolean existsByUserIdAndRoleId(Long userId, Long roleId);
}
