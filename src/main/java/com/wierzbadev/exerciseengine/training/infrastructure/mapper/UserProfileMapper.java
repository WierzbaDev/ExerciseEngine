package com.wierzbadev.exerciseengine.training.infrastructure.mapper;

import com.wierzbadev.exerciseengine.training.domain.profile.UserProfile;
import com.wierzbadev.exerciseengine.training.domain.template.valueobject.SessionDurationRange;
import com.wierzbadev.exerciseengine.training.infrastructure.entity.SessionDurationRangeEmbeddable;
import com.wierzbadev.exerciseengine.training.infrastructure.entity.UserProfileEntity;
import org.springframework.stereotype.Component;

@Component
public class UserProfileMapper {

    public UserProfile toDomain(UserProfileEntity e) {

        SessionDurationRange range = new SessionDurationRange(
                e.getDurationRange().getMinMinutes(),
                e.getDurationRange().getMaxMinutes()
        );

        return UserProfile.restore(
                e.getId(),
                e.getKeycloakId(),
                e.getGoal(),
                e.getLevel(),
                e.getProfile(),
                e.getDaysPerWeek(),
                e.getAvailableEquipments(),
                range
        );
    }

    public UserProfileEntity toEntity(UserProfile d) {
        UserProfileEntity entity = new UserProfileEntity();

        entity.setId(d.id());
        entity.setKeycloakId(d.keycloakId());
        entity.setGoal(d.goal());
        entity.setLevel(d.level());
        entity.setProfile(d.fatigueTolerance());
        entity.setDaysPerWeek(d.daysPerWeek());
        entity.setAvailableEquipments(d.availableEquipments());
        entity.setDurationRange(new SessionDurationRangeEmbeddable(
                d.sessionDuration().minMinutes(),
                d.sessionDuration().maxMinutes()
        ));

        return entity;
    }
}
