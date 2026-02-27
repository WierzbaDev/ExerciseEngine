package com.wierzbadev.exerciseengine.training.domain;

import com.wierzbadev.exerciseengine.training.domain.progression.Progression;
import com.wierzbadev.exerciseengine.training.domain.valueobject.ExerciseName;
import com.wierzbadev.exerciseengine.training.domain.valueobject.Reps;
import com.wierzbadev.exerciseengine.training.domain.valueobject.Weight;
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
