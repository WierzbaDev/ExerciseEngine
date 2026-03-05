package com.wierzbadev.exerciseengine.terms.infrastructure.persistence.repository;

import com.wierzbadev.exerciseengine.terms.infrastructure.entity.TermsEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;
import java.util.UUID;

public interface SpringTermsRepository extends JpaRepository<TermsEntity, UUID> {

    Optional<TermsEntity> findTopByOrderByVersionDesc();

    boolean existsByVersion(int version);

    Optional<TermsEntity> findById(UUID id);
}
