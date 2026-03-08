package com.wierzbadev.exerciseengine.billing.application.entitlement.port;

public interface EntitlementQuery {

    boolean canWorkout(String userId);

    boolean isPremium(String userId);

}
