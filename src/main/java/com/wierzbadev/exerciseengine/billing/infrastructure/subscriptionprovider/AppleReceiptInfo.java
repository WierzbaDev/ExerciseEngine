package com.wierzbadev.exerciseengine.billing.infrastructure.subscriptionprovider;

import lombok.Data;

@Data
public class AppleReceiptInfo {
    private String productId;
    private String expiresDateMs;
    private String originalTransactionId;
}
