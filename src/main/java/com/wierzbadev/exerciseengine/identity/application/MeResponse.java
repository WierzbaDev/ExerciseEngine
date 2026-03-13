package com.wierzbadev.exerciseengine.identity.application;

import com.wierzbadev.exerciseengine.billing.application.port.SubscriptionDto;
import com.wierzbadev.exerciseengine.training.application.adatper.UserProfileDto;

public record MeResponse(
        String id,
        String username,
        String email,
        UserProfileDto profile,
        SubscriptionDto subscription
) {
}
