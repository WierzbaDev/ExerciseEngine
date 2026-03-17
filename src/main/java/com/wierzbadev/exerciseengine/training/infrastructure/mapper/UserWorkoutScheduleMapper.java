package com.wierzbadev.exerciseengine.training.infrastructure.mapper;

import com.wierzbadev.exerciseengine.training.domain.schedule.UserWorkoutSchedule;
import com.wierzbadev.exerciseengine.training.domain.schedule.vo.UserWorkoutScheduleId;
import com.wierzbadev.exerciseengine.training.infrastructure.entity.UserWorkoutScheduleEntity;
import org.springframework.stereotype.Component;

@Component
public class UserWorkoutScheduleMapper {

    public UserWorkoutSchedule toDomain(UserWorkoutScheduleEntity e) {
        return UserWorkoutSchedule.restore(
                new UserWorkoutScheduleId(e.getId()),
                e.getKeycloakId(),
                e.getDays()
        );
    }

    public UserWorkoutScheduleEntity toEntity(UserWorkoutSchedule d) {
        UserWorkoutScheduleEntity entity = new UserWorkoutScheduleEntity();

        if (d.getId() != null) {
            entity.setId(d.getId().id());
        }

        entity.setKeycloakId(d.getKeycloakId());
        entity.setDays(d.getTrainingDays());

        return entity;
    }
}
