package com.wierzbadev.exerciseengine.identity.infrastructure.mapper;

import com.wierzbadev.exerciseengine.identity.domain.User;
import com.wierzbadev.exerciseengine.identity.domain.valueobject.DateOfBirth;
import com.wierzbadev.exerciseengine.identity.domain.valueobject.Email;
import com.wierzbadev.exerciseengine.identity.domain.valueobject.UserId;
import com.wierzbadev.exerciseengine.identity.domain.valueobject.Username;
import com.wierzbadev.exerciseengine.identity.infrastructure.entity.UserEntity;
import org.springframework.stereotype.Component;

@Component
public class UserMapper {

    public User toDomain(UserEntity e) {
        return User.build(
                new UserId(e.getId()),
                e.getKeycloakId(),
                new Email(e.getEmail()),
                new Username(e.getUsername()),
                new DateOfBirth(e.getBirthdate()),
                e.getStatus()
        );
    }

    public UserEntity toEntity(User d) {
        UserEntity entity = new UserEntity();

        if (d.getId() != null) {
            entity.setId(d.getId().value());
        }

        entity.setKeycloakId(d.getKeycloakId());
        entity.setEmail(d.getEmail().value());
        entity.setUsername(d.getUsername().value());
        entity.setBirthdate(d.getDateOfBirth().value());
        entity.setStatus(d.getStatus());

        return entity;
    }
}
