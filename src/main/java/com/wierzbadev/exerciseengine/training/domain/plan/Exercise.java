package com.wierzbadev.exerciseengine.training.domain.plan;

import com.wierzbadev.exerciseengine.training.domain.progression.progression.Progression;
import com.wierzbadev.exerciseengine.training.domain.shared.valueobject.ExerciseName;
import com.wierzbadev.exerciseengine.training.domain.shared.valueobject.Reps;
import com.wierzbadev.exerciseengine.training.domain.shared.valueobject.Weight;
import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor //TODO change to 'PlanExercise'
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
