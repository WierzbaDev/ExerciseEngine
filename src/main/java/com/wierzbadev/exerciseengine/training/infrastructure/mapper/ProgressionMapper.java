package com.wierzbadev.exerciseengine.training.infrastructure.mapper;

import com.wierzbadev.exerciseengine.training.domain.exceptions.progression.ProgressionError;
import com.wierzbadev.exerciseengine.training.domain.exceptions.progression.ProgressionException;
import com.wierzbadev.exerciseengine.training.domain.progression.progression.DoubleProgression;
import com.wierzbadev.exerciseengine.training.domain.progression.progression.LoadProgression;
import com.wierzbadev.exerciseengine.training.domain.progression.progression.Progression;
import com.wierzbadev.exerciseengine.training.domain.progression.progression.RepsProgression;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

@Slf4j
@Component
public class ProgressionMapper {

    public Progression toDomain(String type) {
        return switch (type.toUpperCase()) {
            case "LOAD" -> new LoadProgression();
            case "REPS" -> new RepsProgression();
            case "DOUBLE" -> new DoubleProgression();
            default -> throw new ProgressionException(ProgressionError.UNKNOWN_PROGRESSION_TYPE);
        };
    }

    public String progressionToString(Progression progression) {
        if (progression instanceof LoadProgression) return "LOAD";
        if (progression instanceof RepsProgression) return "REPS";
        if (progression instanceof DoubleProgression) return "DOUBLE";
        log.error("Unknown progression type: {}", progression.getClass());
        throw new ProgressionException(ProgressionError.UNKNOWN_PROGRESSION_TYPE);
    }
}
