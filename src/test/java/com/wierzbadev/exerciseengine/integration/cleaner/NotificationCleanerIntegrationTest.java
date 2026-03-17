package com.wierzbadev.exerciseengine.integration.cleaner;

import com.wierzbadev.exerciseengine.notifications.infrastructure.cleaner.NotificationCleaner;
import com.wierzbadev.exerciseengine.notifications.infrastructure.entity.NotificationEntity;
import jakarta.persistence.EntityManager;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;

import static org.assertj.core.api.Assertions.assertThat;

@SpringBootTest
@Transactional
class NotificationCleanerIntegrationTest {

    @Autowired
    private EntityManager em;

    @Autowired
    private NotificationCleaner cleaner;

    @Test
    void should_delete_notifications_for_user() {
        // given
        String keycloakId = "user-1";

        NotificationEntity n1 = new NotificationEntity();
        n1.setKeycloakId(keycloakId);
        n1.setTitle("Notification 1");
        n1.setRead(false);
        n1.setCreatedAt(LocalDateTime.now());
        n1.setMessage("test1");

        NotificationEntity n2 = new NotificationEntity();
        n2.setKeycloakId(keycloakId);
        n2.setTitle("Notification 1");
        n2.setRead(false);
        n2.setCreatedAt(LocalDateTime.now());
        n2.setMessage("test2");

        NotificationEntity other = new NotificationEntity();
        other.setKeycloakId("other-user");
        other.setTitle("Notification 2");
        other.setRead(false);
        other.setCreatedAt(LocalDateTime.now());
        other.setMessage("other");

        em.persist(n1);
        em.persist(n2);
        em.persist(other);

        em.flush();
        em.clear();

        // when
        cleaner.deleteByKeycloakId(keycloakId);

        em.flush();
        em.clear();

        // then
        Long countUser = em.createQuery(
                "select count(n) from NotificationEntity n where n.keycloakId = :id",
                Long.class
        ).setParameter("id", keycloakId).getSingleResult();

        Long countOther = em.createQuery(
                "select count(n) from NotificationEntity n where n.keycloakId = :id",
                Long.class
        ).setParameter("id", "other-user").getSingleResult();

        assertThat(countUser).isZero();
        assertThat(countOther).isEqualTo(1);
    }

    @Test
    void should_not_throw_when_no_notifications() {
        cleaner.deleteByKeycloakId("no-user");
    }
}
