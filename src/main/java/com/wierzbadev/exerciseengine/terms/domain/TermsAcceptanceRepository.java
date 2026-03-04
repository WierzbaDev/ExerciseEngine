package com.wierzbadev.exerciseengine.terms.domain;

import com.wierzbadev.exerciseengine.terms.domain.valueobject.TermsId;

public interface TermsAcceptanceRepository {

    boolean existsByKeycloakIdAndTermsId(String keycloakId, TermsId termsId);

    void save(TermsAcceptance acceptance);
}
