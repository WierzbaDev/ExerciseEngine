package com.wierzbadev.exerciseengine.billing.infrastructure.listener;

import lombok.Data;

@Data
public class PlayNotification {
    private String purchaseToken;
    private String productId;
    private String userId;

    private int notificationType;
}
