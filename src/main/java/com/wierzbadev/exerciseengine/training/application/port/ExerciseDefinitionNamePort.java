package com.wierzbadev.exerciseengine.training.application.port;

import java.util.Map;
import java.util.Set;

public interface ExerciseDefinitionNamePort {

    Map<Long, String> getExerciseDefinitionNames(Set<Long> ids);
}
