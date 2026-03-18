package com.wierzbadev.exerciseengine.training.application.schedule;

import com.wierzbadev.exerciseengine.training.domain.schedule.UserWorkoutSchedule;
import com.wierzbadev.exerciseengine.training.domain.schedule.UserWorkoutScheduleRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
@Slf4j
public class CreateUserWorkoutScheduleUseCase {

    private final UserWorkoutScheduleRepository repository;

    @Transactional
    public void createSchedule(String keycloakId, int sessions) {

        if (repository.existsByKeycloakId(keycloakId)) {
            log.info("UserWorkoutSchedule already exists for keycloakId = {}", keycloakId);
            return;
        }

        UserWorkoutSchedule schedule = UserWorkoutSchedule.of(
                keycloakId,
                sessions
        );

        repository.save(schedule);

        log.info("Create schedule for user: {}", schedule.getKeycloakId());
    }
}
