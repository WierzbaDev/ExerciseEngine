package com.wierzbadev.exerciseengine.identity.infrastructure.persistence.jpa;

import com.wierzbadev.exerciseengine.identity.domain.User;
import com.wierzbadev.exerciseengine.identity.domain.UserRepository;
import com.wierzbadev.exerciseengine.identity.infrastructure.mapper.UserMapper;
import com.wierzbadev.exerciseengine.identity.infrastructure.persistence.repository.SpringUserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

@Repository
@RequiredArgsConstructor
public class JpaUserRepository implements UserRepository {

    private final SpringUserRepository repository;
    private final UserMapper mapper;

    @Override
    public void save(User user) {
        repository.save(mapper.toEntity(user));
    }

    @Override
    public boolean existsByUsername(String username) {
        return repository.existsByUsername(username);
    }

    @Override
    public boolean existsByKeycloakId(String keycloakId) {
        return repository.existsByKeycloakId(keycloakId);
    }
}
