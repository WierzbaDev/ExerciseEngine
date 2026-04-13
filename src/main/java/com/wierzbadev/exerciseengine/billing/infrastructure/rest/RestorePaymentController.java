package com.wierzbadev.exerciseengine.billing.infrastructure.rest;

import com.wierzbadev.exerciseengine.billing.application.payment.PaymentVerificationCommand;
import com.wierzbadev.exerciseengine.billing.application.payment.VerifyPaymentTransactionUseCase;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/billing/restore")
public class RestorePaymentController {

    private final VerifyPaymentTransactionUseCase useCase;

    @PostMapping
    public ResponseEntity<Void> restoreProducts(
            @AuthenticationPrincipal Jwt jwt,
            @RequestBody @Valid PaymentVerificationRequest request) {

        String keycloakId = jwt.getSubject();

        var cmd = new PaymentVerificationCommand(
            request.provider(),
            request.productId(),
            request.purchaseToken()
        );

        useCase.execute(keycloakId, cmd);
        return ResponseEntity.ok().build();
    }
}
