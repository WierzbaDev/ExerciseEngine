package com.wierzbadev.exerciseengine.billing.infrastructure.subscriptionprovider;

import lombok.Data;

@Data
public class AppleJwsPayload {

    private String transactionId;
    private String originalTransactionId;
    private String productId;
    private String bundleId;
    private Long expiresDate;
    private String environment;
}
