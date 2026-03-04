package com.wierzbadev.exerciseengine.terms.domain;

import com.wierzbadev.exerciseengine.terms.domain.valueobject.TermsId;
import lombok.AccessLevel;
import lombok.AllArgsConstructor;
import lombok.Getter;

import java.time.Instant;

@Getter
@AllArgsConstructor(access = AccessLevel.PRIVATE)
public class Terms {
    private final TermsId id;
    private final int version;
    private final String content;
    private final Instant effectiveFrom;

    public static Terms createNew(int version, String content) {
        return new Terms(
                TermsId.newId(),
                version,
                content,
                Instant.now()
        );
    }

    public static Terms restore(TermsId id, int version, String content, Instant effectiveFrom) {
        return new Terms(
                id,
                version,
                content,
                effectiveFrom
        );
    }
}
