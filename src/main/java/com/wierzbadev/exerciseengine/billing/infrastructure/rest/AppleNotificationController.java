package com.wierzbadev.exerciseengine.billing.infrastructure.rest;

import com.apple.itunes.storekit.verification.SignedDataVerifier;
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

    private final SignedDataVerifier verifier;

    @PostMapping("/notifications")
    public ResponseEntity<Void> handleNotification(@RequestBody Map<String, String> body) {
        body.forEach((key, value) -> {
            log.info("Key: {}, value: {}", key, value);
        });

        String signedPayload = body.get("signedPayload");
        log.info("Signed payload: {}", signedPayload);

        return ResponseEntity.ok().build();
    }
}
