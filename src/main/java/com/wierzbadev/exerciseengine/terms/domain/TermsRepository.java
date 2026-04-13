package com.wierzbadev.exerciseengine.terms.domain;

import java.util.Optional;
import java.util.UUID;

public interface TermsRepository {
    boolean existsByVersion(int version);
    Optional<Terms> findLatest();
    UUID findLatestId();
    void save(Terms terms);
}
