package com.wierzbadev.exerciseengine.billing.infrastructure.mapper;

import com.apple.itunes.storekit.model.JWSTransactionDecodedPayload;
import com.apple.itunes.storekit.model.ResponseBodyV2DecodedPayload;
import com.apple.itunes.storekit.verification.SignedDataVerifier;
import com.wierzbadev.exerciseengine.billing.application.payment.events.AppleNotificationEvent;
import com.wierzbadev.exerciseengine.billing.application.payment.events.AppleNotificationType;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

import java.time.Instant;

@Slf4j
@Component
@RequiredArgsConstructor
public class AppleNotificationMapper {

    private final SignedDataVerifier verifier;

    public AppleNotificationEvent map(ResponseBodyV2DecodedPayload payload) {

        var data = payload.getData();

        if  (data == null) {
            throw new IllegalStateException("Missing data");
        }

        var transaction = decodeTransaction(data.getSignedTransactionInfo());

        return new AppleNotificationEvent(
                mapType(payload),
                transaction.getOriginalTransactionId(),
                transaction.getProductId(),
                toInstant(transaction.getExpiresDate())
        );
    }

    private JWSTransactionDecodedPayload decodeTransaction(String signedTransaction) {

        if (signedTransaction == null) {
            throw new IllegalStateException("Missing signedTransactionInfo");
        }

        try {
            return verifier.verifyAndDecodeTransaction(signedTransaction);
        } catch (Exception e) {
            throw new IllegalStateException("Failed to decode transaction", e);
        }
    }

    private AppleNotificationType mapType(ResponseBodyV2DecodedPayload payload) {

        var type = payload.getNotificationType();

        if (type == null) {
            throw new IllegalStateException("Missing notificationType");
        }

        return switch (type) {

            case SUBSCRIBED -> AppleNotificationType.SUBSCRIBED;

            case DID_RENEW -> AppleNotificationType.RENEWED;

            case EXPIRED -> AppleNotificationType.EXPIRED;

            case DID_FAIL_TO_RENEW -> AppleNotificationType.PAST_DUE;

            case GRACE_PERIOD_EXPIRED -> AppleNotificationType.EXPIRED;

            case REFUND -> AppleNotificationType.REFUNDED;

            case REVOKE -> AppleNotificationType.REFUNDED; // treat as revoke access

            case DID_CHANGE_RENEWAL_PREF,
                 DID_CHANGE_RENEWAL_STATUS,
                 OFFER_REDEEMED,
                 PRICE_INCREASE,
                 RENEWAL_EXTENDED,
                 RENEWAL_EXTENSION,
                 REFUND_DECLINED,
                 REFUND_REVERSED,
                 CONSUMPTION_REQUEST,
                 EXTERNAL_PURCHASE_TOKEN,
                 ONE_TIME_CHARGE,
                 RESCIND_CONSENT,
                 TEST -> {

                log.info("Ignoring Apple notification type: {}", type);
                yield AppleNotificationType.IGNORED;
            }
        };
    }

    private Instant toInstant(Long millis) {
        return millis != null ? Instant.ofEpochMilli(millis) : null;
    }
}
