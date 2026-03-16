package com.wierzbadev.exerciseengine.training.application.todayworkout;

public interface TodayWorkoutQueryRepository {
    TodayWorkoutResponse findByKeycloakId(String keycloakId);
}
