package com.wierzbadev.exerciseengine.training.infrastructure.persistence.jpa;

import com.wierzbadev.exerciseengine.training.domain.profile.UserProfile;
import com.wierzbadev.exerciseengine.training.domain.profile.UserProfileRepository;
import com.wierzbadev.exerciseengine.training.infrastructure.mapper.UserProfileMapper;
import com.wierzbadev.exerciseengine.training.infrastructure.persistence.repository.SpringUserProfileRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
@RequiredArgsConstructor
public class JpaUserProfileRepository implements UserProfileRepository {

    private final SpringUserProfileRepository repository;
    private final UserProfileMapper mapper;

    @Override
    public void save(UserProfile userProfile) {
        repository.save(mapper.toEntity(userProfile));
    }

    @Override
    public Optional<UserProfile> findByKeycloakId(String keycloakId) {
        return repository.findByKeycloakId(keycloakId)
                .map(mapper::toDomain);
    }

    @Override
    public boolean existsByKeycloakId(String keycloakId) {
        return repository.existsByKeycloakId(keycloakId);
    }
}
