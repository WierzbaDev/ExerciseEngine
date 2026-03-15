package com.wierzbadev.exerciseengine.identity.application.port;

import com.wierzbadev.exerciseengine.billing.application.port.SubscriptionDto;

public interface UserSubscriptionPort {
    SubscriptionDto getSubscription(String keycloakId);
}
