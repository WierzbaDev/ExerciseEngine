package com.wierzbadev.exerciseengine.training.application.schedule;

import com.wierzbadev.exerciseengine.training.application.schedule.response.WorkoutScheduleDto;
import com.wierzbadev.exerciseengine.training.domain.exceptions.schedule.ScheduleError;
import com.wierzbadev.exerciseengine.training.domain.exceptions.schedule.ScheduleException;
import com.wierzbadev.exerciseengine.training.domain.schedule.UserWorkoutSchedule;
import com.wierzbadev.exerciseengine.training.domain.schedule.UserWorkoutScheduleRepository;
import com.wierzbadev.exerciseengine.training.domain.schedule.WeeklyProgressDto;
import com.wierzbadev.exerciseengine.training.domain.session.WorkoutSessionRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
@Slf4j
public class GetUserWorkoutScheduleUseCase {

    private final UserWorkoutScheduleRepository repository;
    private final WorkoutSessionRepository workoutSessionRepository;

    public WorkoutScheduleDto getUserWorkoutSchedule(String keycloakId) {
        UserWorkoutSchedule schedule = repository.findByKeycloakId(keycloakId)
                .orElseThrow(() -> new ScheduleException(ScheduleError.NOT_FOUND));


        var progress = workoutSessionRepository.getWeeklyProgressByKeycloakId(keycloakId);

        return toDto(schedule, progress);
    }

    private WorkoutScheduleDto toDto(UserWorkoutSchedule schedule, WeeklyProgressDto progress) {
        return new WorkoutScheduleDto(
                schedule.getTrainingDays(),
                progress.completed(),
                progress.target()
        );
    }
}
