package com.wierzbadev.exerciseengine.billing.infrastructure.mapper;

import com.wierzbadev.exerciseengine.billing.domain.payment.valueobject.UserId;
import com.wierzbadev.exerciseengine.billing.domain.subscription.Subscription;
import com.wierzbadev.exerciseengine.billing.infrastructure.entity.SubscriptionEntity;
import org.springframework.stereotype.Component;

@Component
public class SubscriptionMapper {

    public Subscription toDomain(SubscriptionEntity e) {
        return Subscription.restore(
                e.getId(),
                new UserId(e.getKeycloakId()),
                e.getPlanType(),
                e.getStatus(),
                e.getExpiresAt(),
                e.getTrialLimit(),
                e.getTrialUsed()
        );
    }

    public SubscriptionEntity toEntity(Subscription d) {
        SubscriptionEntity entity = new SubscriptionEntity();

        entity.setId(d.getSubscriptionId());
        entity.setKeycloakId(d.getUserId().keycloakId());
        entity.setPlanType(d.getPlanType());
        entity.setStatus(d.getStatus());
        entity.setExpiresAt(d.getExpiresAt());
        entity.setTrialLimit(d.getTrialLimit());
        entity.setTrialUsed(d.getTrialUsed());

        return entity;
    }
}
