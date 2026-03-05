package com.wierzbadev.exerciseengine.terms.infrastructure.persistence.jpa;

import com.wierzbadev.exerciseengine.terms.domain.TermsAcceptance;
import com.wierzbadev.exerciseengine.terms.domain.TermsAcceptanceRepository;
import com.wierzbadev.exerciseengine.terms.domain.valueobject.TermsId;
import com.wierzbadev.exerciseengine.terms.infrastructure.mapper.TermsAcceptanceMapper;
import com.wierzbadev.exerciseengine.terms.infrastructure.persistence.repository.SpringTermsAcceptanceRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

@Repository
@RequiredArgsConstructor
public class JpaTermsAcceptanceRepository implements TermsAcceptanceRepository {

    private final SpringTermsAcceptanceRepository repository;
    private final TermsAcceptanceMapper mapper;

    @Override
    public boolean existsByKeycloakIdAndTermsId(String keycloakId, TermsId termsId) {
        return repository.existsByKeycloakIdAndTermsId(keycloakId, termsId.value());
    }

    @Override
    public void save(TermsAcceptance acceptance) {
        repository.save(mapper.toEntity(acceptance));
    }
}
