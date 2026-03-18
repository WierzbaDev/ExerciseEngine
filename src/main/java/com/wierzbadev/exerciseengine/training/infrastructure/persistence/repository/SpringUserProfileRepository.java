package com.wierzbadev.exerciseengine.training.infrastructure.persistence.repository;

import com.wierzbadev.exerciseengine.training.infrastructure.entity.UserProfileEntity;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface SpringUserProfileRepository extends JpaRepository<UserProfileEntity, Long> {

    @EntityGraph(attributePaths = "availableEquipments")
    Optional<UserProfileEntity> findByKeycloakId(String keycloakId);

    boolean existsByKeycloakId(String keycloakId);

    void deleteByKeycloakId(String keycloakId);
}
