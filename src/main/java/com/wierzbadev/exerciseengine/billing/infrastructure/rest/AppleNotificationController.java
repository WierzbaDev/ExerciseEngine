package com.wierzbadev.exerciseengine.billing.infrastructure.rest;

import com.apple.itunes.storekit.verification.SignedDataVerifier;
import com.wierzbadev.exerciseengine.billing.application.payment.HandleAppleNotificationUseCase;
import com.wierzbadev.exerciseengine.billing.infrastructure.mapper.AppleNotificationMapper;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@Slf4j
@RestController
@RequestMapping("/api/v1/apple")
@RequiredArgsConstructor
public class AppleNotificationController {

    private final HandleAppleNotificationUseCase useCase;
    private final SignedDataVerifier verifier;
    private final AppleNotificationMapper mapper;

    @PostMapping("/notifications")
    public ResponseEntity<Void> handleNotification(@RequestBody Map<String, String> body) {

        String signedPayload = body.get("signedPayload");

        if (signedPayload == null) {
            log.warn("Missing signedPayload");
            return ResponseEntity.badRequest().build();
        }

        try {
            var payload = verifier.verifyAndDecodeNotification(signedPayload);

            var event = mapper.map(payload);

            log.info("Apple event received: type={}, tx={}",
                    event.type(),
                    event.originalTransactionId());

            useCase.handle(event);

        } catch (IllegalStateException e) {
            log.error("Invalid Apple notification", e);
            return ResponseEntity.ok().build();
        } catch (Exception e) {
            log.error("Failed to process Apple notification", e);

            return ResponseEntity.internalServerError().build();
        }

        return ResponseEntity.ok().build();
    }
}
