package com.wierzbadev.exerciseengine.identity.infrastructure.config;

import com.wierzbadev.exerciseengine.identity.domain.CurrentUserProvider;
import com.wierzbadev.exerciseengine.identity.domain.valueobject.CurrentIdentity;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;

@Component
public class KeycloakIAMService implements CurrentUserProvider {

    @Override
    @Transactional
    public CurrentIdentity getCurrentIdentity() {
        Authentication authentication = SecurityContextHolder
                .getContext()
                .getAuthentication();

        if (authentication == null || !(authentication.getPrincipal() instanceof Jwt jwt)) {
            throw new IllegalStateException("Unauthenticated request");
        }

        LocalDate dateOfBirth = LocalDate.parse(jwt.getClaim("birthdate"));

        return new CurrentIdentity(
                jwt.getSubject(),
                jwt.getClaim("email"),
                jwt.getClaim("name"),
                dateOfBirth
        );
    }
}
