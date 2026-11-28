package com.wierzbadev.exerciseengine.integration.cleaner;

import com.wierzbadev.exerciseengine.billing.domain.payment.valueobject.PaymentStatus;
import com.wierzbadev.exerciseengine.billing.domain.payment.valueobject.Provider;
import com.wierzbadev.exerciseengine.billing.infrastructure.cleaner.BillingCleaner;
import com.wierzbadev.exerciseengine.billing.infrastructure.entity.PaymentTransactionEntity;
import com.wierzbadev.exerciseengine.billing.infrastructure.entity.SubscriptionEntity;
import com.wierzbadev.exerciseengine.billing.infrastructure.persistence.repository.SpringPaymentTransactionRepository;
import com.wierzbadev.exerciseengine.billing.infrastructure.persistence.repository.SpringSubscriptionRepository;
import jakarta.persistence.EntityManager;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.transaction.annotation.Transactional;

import java.time.Instant;

import static org.assertj.core.api.Assertions.assertThat;

@SpringBootTest
@Transactional
public class BillingCleanerIntegrationTest {

    @Autowired
    private EntityManager em;

    @Autowired
    private SpringSubscriptionRepository springSubscriptionRepository;

    @Autowired
    private SpringPaymentTransactionRepository transactionRepository;

    @Autowired
    private BillingCleaner billingCleaner;

    @Test
    void delete_all_data() {
        String keycloakId = "keycloakId";

        PaymentTransactionEntity transaction = new PaymentTransactionEntity();
        transaction.setKeycloakId(keycloakId);
        transaction.setProviderTransactionId("wdwd");
        transaction.setProvider(Provider.GOOGLE);
        transaction.setStatus(PaymentStatus.SUCCESS);

        transactionRepository.save(transaction);
        em.persist(transaction);

        SubscriptionEntity subscription = new SubscriptionEntity();
        subscription.setKeycloakId(keycloakId);
        subscription.setExpiresAt(Instant.now());

        springSubscriptionRepository.save(subscription);

        em.persist(subscription);

        em.flush();
        em.clear();

        billingCleaner.deleteByKeycloakId(keycloakId);

        em.flush();
        em.clear();

        Long subscriptionCount = em.createQuery(
                "select count(e) from SubscriptionEntity e", Long.class
        ).getSingleResult();

        Long transactionCount = em.createQuery(
                "select count(e) from PaymentTransactionEntity e", Long.class
        ).getSingleResult();

        assertThat(subscriptionCount).isZero();
        assertThat(transactionCount).isZero();
    }


}
