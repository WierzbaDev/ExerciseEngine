package com.wierzbadev.exerciseengine.terms.domain;

import com.wierzbadev.exerciseengine.terms.domain.valueobject.TermsId;

import java.util.Optional;

public interface TermsRepository {
    boolean existsByVersion(int version);
    Optional<Terms> findLatest();
    void save(Terms terms);
    Optional<Terms> findByTermsId(TermsId termsId);
}
