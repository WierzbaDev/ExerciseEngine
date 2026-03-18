package com.wierzbadev.exerciseengine.training.infrastructure.persistence.jpa;

import com.wierzbadev.exerciseengine.training.application.port.ExerciseDefinitionNamePort;
import com.wierzbadev.exerciseengine.training.domain.template.ExerciseDefinition;
import com.wierzbadev.exerciseengine.training.domain.template.ExerciseDefinitionRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;

@Repository
@RequiredArgsConstructor
public class JpaExerciseDefinitionPort implements ExerciseDefinitionNamePort {

    private final ExerciseDefinitionRepository repository;

    @Override
    public Map<Long, String> getExerciseDefinitionNames(Set<Long> ids) {
        return repository.findDefinitionsByIds(ids).stream()
                .collect(Collectors.toMap(
                        ExerciseDefinition::getId,
                        d -> d.getName().name()
                ));
    }
}
