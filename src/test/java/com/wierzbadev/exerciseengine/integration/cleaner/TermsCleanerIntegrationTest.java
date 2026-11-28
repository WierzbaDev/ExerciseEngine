package com.wierzbadev.exerciseengine.integration.cleaner;

import com.wierzbadev.exerciseengine.terms.infrastructure.cleaner.TermsCleaner;
import com.wierzbadev.exerciseengine.terms.infrastructure.entity.TermsAcceptanceEntity;
import com.wierzbadev.exerciseengine.terms.infrastructure.entity.TermsEntity;
import jakarta.persistence.EntityManager;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import org.springframework.transaction.annotation.Transactional;

import java.time.Instant;
import java.util.UUID;

import static org.assertj.core.api.Assertions.assertThat;

@SpringBootTest
@Transactional
class TermsCleanerIntegrationTest {

    @Autowired
    private EntityManager em;

    @Autowired
    private TermsCleaner cleaner;

    @Test
    void should_delete_terms_acceptance_for_user() {
        // given
        String keycloakId = "user-1";

        // high versions: DevTermsInitializer already seeds version 1 in the dev profile
        TermsEntity term1 = terms(101);
        TermsEntity term2 = terms(102);
        TermsEntity term3 = terms(103);

        em.persist(term1);
        em.persist(term2);
        em.persist(term3);

        em.flush();

        TermsAcceptanceEntity t1 = new TermsAcceptanceEntity();
        t1.setKeycloakId(keycloakId);
        t1.setTerms(term1);
        t1.setAcceptedAt(Instant.now());

        TermsAcceptanceEntity t2 = new TermsAcceptanceEntity();
        t2.setKeycloakId(keycloakId);
        t2.setTerms(term2);
        t2.setAcceptedAt(Instant.now());

        TermsAcceptanceEntity otherUser = new TermsAcceptanceEntity();
        otherUser.setKeycloakId("other-user");
        otherUser.setTerms(term3);
        otherUser.setAcceptedAt(Instant.now());

        em.persist(t1);
        em.persist(t2);
        em.persist(otherUser);

        em.flush();
        em.clear();

        // when
        cleaner.deleteByKeycloakId(keycloakId);

        em.flush();
        em.clear();

        // then
        Long countUser = em.createQuery(
                "select count(t) from TermsAcceptanceEntity t where t.keycloakId = :id",
                Long.class
        ).setParameter("id", keycloakId).getSingleResult();

        Long countOther = em.createQuery(
                "select count(t) from TermsAcceptanceEntity t where t.keycloakId = :id",
                Long.class
        ).setParameter("id", "other-user").getSingleResult();

        assertThat(countUser).isZero();
        assertThat(countOther).isEqualTo(1);
    }

    private static TermsEntity terms(int version) {
        TermsEntity terms = new TermsEntity();
        terms.setId(UUID.randomUUID());
        terms.setVersion(version);
        terms.setContent("");
        terms.setEffectiveFrom(Instant.now());
        return terms;
    }
}