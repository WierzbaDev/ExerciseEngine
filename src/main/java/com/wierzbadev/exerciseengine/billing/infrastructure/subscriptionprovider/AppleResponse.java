package com.wierzbadev.exerciseengine.billing.infrastructure.subscriptionprovider;

import lombok.Data;

import java.util.List;

@Data
public class AppleResponse {
    private int status;
    private List<AppleReceiptInfo> latestReceiptInfo;
}
