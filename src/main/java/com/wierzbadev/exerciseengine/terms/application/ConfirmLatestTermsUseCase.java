package com.wierzbadev.exerciseengine.terms.application;

import com.wierzbadev.exerciseengine.terms.domain.Terms;
import com.wierzbadev.exerciseengine.terms.domain.TermsAcceptance;
import com.wierzbadev.exerciseengine.terms.domain.TermsAcceptanceRepository;
import com.wierzbadev.exerciseengine.terms.domain.TermsRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Slf4j
@Service
@RequiredArgsConstructor
public class ConfirmLatestTermsUseCase {

    private final TermsPolicy policy;
    private final TermsRepository repository;
    private final TermsAcceptanceRepository acceptanceRepository;

    @Transactional
    public void execute(String keycloakId) {
        Terms terms = repository.findLatest()
                .orElseThrow(() -> new IllegalArgumentException("Terms not found"));

        boolean alreadyConfirmed = acceptanceRepository.existsByKeycloakIdAndTermsId(
                keycloakId, terms.getId()
        );

        if (alreadyConfirmed) {
            log.warn("Terms with id {} already confirmed for {}", terms.getId(), keycloakId);
            return;
        }

        TermsAcceptance acceptance = TermsAcceptance.accept(keycloakId, terms.getId());

        log.info("Accepted terms with id {} for {}", terms.getId(), keycloakId);
        acceptanceRepository.save(acceptance);

        policy.invalidateCache(keycloakId);
    }
}
