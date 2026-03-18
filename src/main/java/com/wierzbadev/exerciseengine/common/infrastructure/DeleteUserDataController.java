package com.wierzbadev.exerciseengine.common.infrastructure;

import com.wierzbadev.exerciseengine.common.application.DeleteUserDataUseCase;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/user/delete")
public class DeleteUserDataController {

    private final DeleteUserDataUseCase useCase;

    @PostMapping
    public ResponseEntity<Void> delete(@AuthenticationPrincipal Jwt jwt) {
        String subject = jwt.getSubject();
        useCase.execute(subject);
        return ResponseEntity.noContent().build();
    }
}
