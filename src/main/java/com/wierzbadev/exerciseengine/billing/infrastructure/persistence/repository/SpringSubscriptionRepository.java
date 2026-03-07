package com.wierzbadev.exerciseengine.billing.infrastructure.persistence.repository;

import com.wierzbadev.exerciseengine.billing.infrastructure.entity.SubscriptionEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface SpringSubscriptionRepository extends JpaRepository<SubscriptionEntity, String> {
    boolean existsByKeycloakId(String keycloakId);
}
