package com.wierzbadev.exerciseengine.identity.infrastructure.persistence.repository;

import com.wierzbadev.exerciseengine.identity.infrastructure.entity.UserEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;

import java.time.LocalDate;
import java.util.Optional;
import java.util.UUID;

public interface SpringUserRepository extends JpaRepository<UserEntity, Long> {
    @Modifying
    @Query(value = """
        INSERT INTO users (keycloak_id, email, username, date_of_birth)
        VALUES (:keycloakId, :email, :username, :dob)
        ON CONFLICT (keycloak_id) DO NOTHING
    """, nativeQuery = true)
    int insertIfNotExists(
            String keycloakId,
            String email,
            String username,
            LocalDate dob
    );

    Optional<UserEntity> findByKeycloakId(String keycloakId);

    boolean existsByUsername(String username);

    boolean existsByKeycloakId(String keycloakId);

    void deleteByKeycloakId(String keycloakId);
}
