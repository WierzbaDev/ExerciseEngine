package com.wierzbadev.exerciseengine.training.infrastructure.mapper;

import com.wierzbadev.exerciseengine.training.domain.progression.progression.DoubleProgression;
import com.wierzbadev.exerciseengine.training.domain.progression.progression.LoadProgression;
import com.wierzbadev.exerciseengine.training.domain.progression.progression.Progression;
import com.wierzbadev.exerciseengine.training.domain.progression.progression.RepsProgression;
import org.springframework.stereotype.Component;

@Component
public class ProgressionMapper {

    public Progression toDomain(String type) {
        return switch (type.toUpperCase()) {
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
