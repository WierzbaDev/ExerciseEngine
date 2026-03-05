package com.wierzbadev.exerciseengine.analytics.domain;

import com.wierzbadev.exerciseengine.analytics.application.ExerciseProgressionDto;

import java.time.LocalDate;
import java.util.List;

public interface ExerciseStatRepository {
    void save(ExerciseStat stat);
    List<ExerciseProgressionDto> findProgress(String keycloakId, Long exerciseId, LocalDate from);
}
