package com.wierzbadev.exerciseengine.billing.infrastructure.subscriptionprovider;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import lombok.Data;

@Data
@JsonIgnoreProperties(ignoreUnknown = true)
public class AppleJwsPayload {

    private String transactionId;
    private String originalTransactionId;
    private String productId;
    private String bundleId;
    private Long expiresDate;
    private String environment;
}
