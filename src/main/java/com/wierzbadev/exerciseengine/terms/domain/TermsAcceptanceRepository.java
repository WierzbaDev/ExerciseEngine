package com.wierzbadev.exerciseengine.terms.domain;

import com.wierzbadev.exerciseengine.terms.domain.valueobject.TermsId;

public interface TermsAcceptanceRepository {

    boolean existsByUserIdAndTermsId(Long userId, TermsId termsId);

    void save(TermsAcceptance acceptance);
}
