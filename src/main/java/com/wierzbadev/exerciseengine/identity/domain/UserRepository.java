package com.wierzbadev.exerciseengine.identity.domain;

public interface UserRepository {
    void save(User user);
    boolean existsByUsername(String username);
    boolean existsByKeycloakId(String keycloakId);
    User findByKeycloakId(String keycloakId);
}
