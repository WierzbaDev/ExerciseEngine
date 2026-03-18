package com.wierzbadev.exerciseengine.identity.infrastructure.persistence.repository;

import com.wierzbadev.exerciseengine.identity.infrastructure.entity.UserEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface SpringUserRepository extends JpaRepository<UserEntity, Long> {
    Optional<UserEntity> findByKeycloakId(String keycloakId);

    boolean existsByUsername(String username);

    boolean existsByKeycloakId(String keycloakId);

    void deleteByKeycloakId(String keycloakId);
}
