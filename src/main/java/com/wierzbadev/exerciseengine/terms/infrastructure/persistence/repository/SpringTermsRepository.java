package com.wierzbadev.exerciseengine.terms.infrastructure.persistence.repository;

import com.wierzbadev.exerciseengine.terms.infrastructure.entity.TermsEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.Optional;
import java.util.UUID;

public interface SpringTermsRepository extends JpaRepository<TermsEntity, UUID> {

    Optional<TermsEntity> findTopByOrderByVersionDesc();

    boolean existsByVersion(int version);

    Optional<TermsEntity> findById(UUID id);

    @Query("""
        SELECT t.id FROM TermsEntity t
        ORDER BY t.effectiveFrom DESC
        LIMIT 1
    """)
    UUID findLatestId();
}
