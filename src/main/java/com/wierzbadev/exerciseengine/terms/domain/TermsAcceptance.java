package com.wierzbadev.exerciseengine.terms.domain;

import com.wierzbadev.exerciseengine.terms.domain.valueobject.TermsId;
import lombok.AccessLevel;
import lombok.AllArgsConstructor;
import lombok.Getter;

import java.time.Instant;

@Getter
@AllArgsConstructor(access = AccessLevel.PRIVATE)
public class TermsAcceptance {

    private final Long id;
    private final Long userId;
    private final TermsId termsId;
    private final Instant acceptedAt;

    public static TermsAcceptance accept(Long userId, TermsId termsId) {
        return new TermsAcceptance(null, userId, termsId, Instant.now());
    }

    public static TermsAcceptance restore(
            Long id, Long userId, TermsId termsId, Instant acceptedAt
    ) {
        return new TermsAcceptance(id, userId, termsId, acceptedAt);
    }
}
