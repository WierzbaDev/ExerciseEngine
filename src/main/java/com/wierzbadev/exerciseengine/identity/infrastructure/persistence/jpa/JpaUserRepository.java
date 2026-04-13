package com.wierzbadev.exerciseengine.identity.infrastructure.persistence.jpa;

import com.wierzbadev.exerciseengine.identity.domain.User;
import com.wierzbadev.exerciseengine.identity.domain.UserRepository;
import com.wierzbadev.exerciseengine.identity.domain.exception.user.UserError;
import com.wierzbadev.exerciseengine.identity.domain.exception.user.UserException;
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
    public User save(User user) {
        var entity = repository.save(mapper.toEntity(user));
        return mapper.toDomain(entity);
    }

    @Override
    public boolean existsByUsername(String username) {
        return repository.existsByUsername(username);
    }

    @Override
    public boolean existsByKeycloakId(String keycloakId) {
        return repository.existsByKeycloakId(keycloakId);
    }

    @Override
    public User findByKeycloakId(String keycloakId) {
        return repository.findByKeycloakId(keycloakId)
                .map(mapper::toDomain)
                .orElseThrow(() -> new UserException(UserError.USER_NOT_FOUND));
    }

    @Override
    public int insertIfNotExists(User user) {

        return repository.insertIfNotExists(
                user.getKeycloakId(),
                user.getEmail().value(),
                user.getUsername().value(),
                user.getDateOfBirth().value()
        );
    }
}
