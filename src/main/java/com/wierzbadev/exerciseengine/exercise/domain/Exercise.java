package com.wierzbadev.exerciseengine.exercise.domain;

import com.wierzbadev.exerciseengine.exercise.domain.progression.Progression;
import com.wierzbadev.exerciseengine.exercise.domain.valueobject.ExerciseName;
import com.wierzbadev.exerciseengine.exercise.domain.valueobject.Reps;
import com.wierzbadev.exerciseengine.exercise.domain.valueobject.Weight;
import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public class Exercise {
    private final Long id;

    private final ExerciseName name;
    private final Weight load;
    private final Reps reps;
    private final Progression progression;
    private final Weight incrementLoad;
    private final Reps repsIncrement;
    private final Reps repRangeMin;
    private final Reps repRangeMax;

    public void increase() {
        progression.increase(this);
    }

    public void regress() {
        load.regress();
    }

    public void regress(double percent) {
        load.regress(percent);
    }
}
