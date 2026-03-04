package com.wierzbadev.exerciseengine.terms.domain;

import java.util.Optional;

public interface TermsRepository {
    boolean existsByVersion(int version);
    Optional<Terms> findLatest();
    void save(Terms terms);
}
