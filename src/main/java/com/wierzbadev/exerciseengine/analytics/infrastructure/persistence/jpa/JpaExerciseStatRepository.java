package com.wierzbadev.exerciseengine.analytics.infrastructure.persistence.jpa;

import com.wierzbadev.exerciseengine.analytics.application.ExerciseProgressionDto;
import com.wierzbadev.exerciseengine.analytics.domain.ExerciseStat;
import com.wierzbadev.exerciseengine.analytics.domain.ExerciseStatRepository;
import com.wierzbadev.exerciseengine.analytics.infrastructure.mapper.ExerciseStatMapper;
import com.wierzbadev.exerciseengine.analytics.infrastructure.persistence.repository.SpringExerciseStatRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;

@Repository
@RequiredArgsConstructor
public class JpaExerciseStatRepository implements ExerciseStatRepository {

    private final SpringExerciseStatRepository repository;
    private final ExerciseStatMapper mapper;

    @Override
    public void save(ExerciseStat stat) {
        repository.save(mapper.toEntity(stat));
    }

    @Override
    public List<ExerciseProgressionDto> findProgress(String keycloakId, Long exerciseId, LocalDate from) {
        return repository.findProgress(keycloakId, exerciseId, from);
    }


}
