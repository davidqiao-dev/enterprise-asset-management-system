package com.qiao.eams.user.repository;

import com.qiao.eams.user.entity.UserEntity;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.Optional;

public interface UserRepository
        extends JpaRepository<UserEntity, Long> {

    @EntityGraph(
            attributePaths = {
                    "userRoles"
                    , "userRoles.role"
            }
    )
    Optional<UserEntity> findByUsername(String username);

    boolean existsByUsername(String username);

    Optional<UserEntity> findByEmail(String email);

    boolean existsByEmail(String email);

    @Query(
            """
                    select distinct u
                    from UserEntity u
                    left join fetch u.userRoles ur
                    left join fetch ur.role
                    where u.username = :username
                    """
    )
    Optional<UserEntity> findByUsernameWithRoles(
            @Param("username") String username);
}
