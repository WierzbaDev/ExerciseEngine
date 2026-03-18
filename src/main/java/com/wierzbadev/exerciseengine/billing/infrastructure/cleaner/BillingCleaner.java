package com.wierzbadev.exerciseengine.billing.infrastructure.cleaner;

import com.wierzbadev.exerciseengine.billing.infrastructure.persistence.repository.SpringPaymentTransactionRepository;
import com.wierzbadev.exerciseengine.billing.infrastructure.persistence.repository.SpringSubscriptionRepository;
import com.wierzbadev.exerciseengine.common.shared.UserDataCleaner;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
@Slf4j
public class BillingCleaner implements UserDataCleaner {

    private final SpringPaymentTransactionRepository paymentTransactionRepository;
    private final SpringSubscriptionRepository springSubscriptionRepository;


    @Override
    @Transactional
    public void deleteByKeycloakId(String keycloakId) {
        paymentTransactionRepository.deleteByKeycloakId(keycloakId);
        springSubscriptionRepository.deleteByKeycloakId(keycloakId);

        log.info("Delete Subscription by Keycloak id {}", keycloakId);
    }
}
