package com.wierzbadev.exerciseengine.terms.infrastructure;

import com.github.benmanes.caffeine.cache.Cache;
import com.github.benmanes.caffeine.cache.Caffeine;
import com.wierzbadev.exerciseengine.terms.application.TermsPolicy;
import com.wierzbadev.exerciseengine.terms.domain.Terms;
import com.wierzbadev.exerciseengine.terms.domain.TermsAcceptanceRepository;
import com.wierzbadev.exerciseengine.terms.domain.TermsRepository;
import com.wierzbadev.exerciseengine.terms.domain.exception.TermsNotFoundException;
import com.wierzbadev.exerciseengine.terms.domain.valueobject.TermsId;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.Duration;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class TermsPolicyImpl implements TermsPolicy {

    private final TermsRepository repository;
    private final TermsAcceptanceRepository acceptanceRepository;

    private final Cache<String, Boolean> cache = Caffeine.newBuilder()
            .expireAfterWrite(Duration.ofMinutes(5))
            .maximumSize(10_000)
            .build();

    @Override
    public boolean hasAccepted(String keycloakId) {
        return cache.get(keycloakId, this::checkAccepted);
    }

    private boolean checkAccepted(String keycloak) {
        UUID termsId = repository.findLatestId();

        return acceptanceRepository
                .existsByKeycloakIdAndTermsId(keycloak, TermsId.of(termsId));
    }

    @Override
    public void invalidateCache(String keycloakId) {
        cache.invalidate(keycloakId);
    }
}
