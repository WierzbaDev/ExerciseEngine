package com.wierzbadev.exerciseengine.terms.infrastructure.persistence.repository;

import com.wierzbadev.exerciseengine.terms.infrastructure.entity.TermsAcceptanceEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface SpringTermsAcceptanceRepository extends JpaRepository<TermsAcceptanceEntity, Long> {
    boolean existsByKeycloakIdAndTermsId(String keycloakId, UUID termsId);

    void deleteByKeycloakId(String keycloakId);
}
