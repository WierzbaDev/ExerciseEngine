package com.wierzbadev.exerciseengine.billing.infrastructure.subscriptionprovider;

import lombok.Data;

import java.util.List;

@Data
public class AppleReceiptResponse {
    private int status;
    private List<LatestReceiptInfo> latest_receipt_info;

    @Data
    public static class LatestReceiptInfo {
        private String product_id;
        private String expires_date_ms;
        private String original_transaction_id;
    }
}
