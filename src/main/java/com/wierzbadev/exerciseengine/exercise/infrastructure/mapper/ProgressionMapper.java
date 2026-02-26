package com.wierzbadev.exerciseengine.exercise.infrastructure.mapper;

import com.wierzbadev.exerciseengine.exercise.domain.progression.DoubleProgression;
import com.wierzbadev.exerciseengine.exercise.domain.progression.LoadProgression;
import com.wierzbadev.exerciseengine.exercise.domain.progression.Progression;
import com.wierzbadev.exerciseengine.exercise.domain.progression.RepsProgression;
import org.springframework.stereotype.Component;

@Component
public class ProgressionMapper {

    public Progression toDomain(String type) {
        return switch (type) {
            case "LOAD" -> new LoadProgression();
            case "REPS" -> new RepsProgression();
            case "DOUBLE" -> new DoubleProgression();
            default -> throw new IllegalArgumentException("Unknown Progression type: " + type);
        };
    }

    public String progressionToString(Progression progression) {
        if (progression instanceof LoadProgression) return "LOAD";
        if (progression instanceof RepsProgression) return "REPS";
        if (progression instanceof DoubleProgression) return "DOUBLE";
        throw new IllegalArgumentException("Unknown Progression type: " + progression.getClass());
    }
}
