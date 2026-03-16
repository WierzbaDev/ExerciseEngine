package com.wierzbadev.exerciseengine.training.infrastructure.persistence.jpa;

import com.wierzbadev.exerciseengine.training.domain.template.ExerciseDefinition;
import com.wierzbadev.exerciseengine.training.domain.template.ExerciseDefinitionRepository;
import com.wierzbadev.exerciseengine.training.infrastructure.mapper.ExerciseDefinitionMapper;
import com.wierzbadev.exerciseengine.training.infrastructure.persistence.repository.SpringJpaExerciseDefinitionRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Set;

@Repository
@RequiredArgsConstructor
public class JpaExerciseDefinitionRepository implements ExerciseDefinitionRepository {

    private final SpringJpaExerciseDefinitionRepository repository;
    private final ExerciseDefinitionMapper mapper;


    @Override
    public ExerciseDefinition save(ExerciseDefinition definition) {
        var entity = repository.save(mapper.toEntity(definition));
        return mapper.toDomain(entity);
    }

    @Override
    public boolean existsById(Long id) {
        return repository.existsById(id);
    }

    @Override
    public Set<Long> findExistingIds(Set<Long> ids) {
        return repository.findExistingIds(ids);
    }

    @Override
    public List<ExerciseDefinition> findDefinitionsByIds(Set<Long> ids) {
        return repository.findAllById(ids).stream()
                .map(mapper::toDomain)
                .toList();
    }
}
