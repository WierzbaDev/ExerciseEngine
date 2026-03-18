package com.wierzbadev.exerciseengine.identity.infrastructure.config;

import jakarta.ws.rs.NotFoundException;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.keycloak.admin.client.Keycloak;
import org.springframework.stereotype.Service;

@Slf4j
@Service
@RequiredArgsConstructor
public class KeycloakUserService {
    private final Keycloak keycloak;

    private final KeycloakProperties props;

    public void deleteUser(String userId) {
        try {
            keycloak.realm(props.getRealm())
                    .users()
                    .get(userId)
                    .remove();
        } catch (NotFoundException e) {
            log.info("User with id {} already deleted", userId);
        }
    }
}
