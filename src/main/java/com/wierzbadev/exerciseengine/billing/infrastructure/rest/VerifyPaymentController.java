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
@RequestMapping("/api/v1/payment")
public class VerifyPaymentController {

    private final VerifyPaymentTransactionUseCase useCase;

    @PostMapping("/verify")
    public ResponseEntity<?> verifyPayment(@AuthenticationPrincipal Jwt jwt, @RequestBody @Valid PaymentVerificationRequest request) {
        String subject = jwt.getSubject();
        PaymentVerificationCommand cmd = new PaymentVerificationCommand(
                request.provider(),
                request.productId(),
                request.providerTransactionId()
        );

        useCase.execute(subject, cmd);

        return ResponseEntity.ok().build();
    }
}
