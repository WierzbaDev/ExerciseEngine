package com.wierzbadev.exerciseengine.training.domain.plan;

import com.wierzbadev.exerciseengine.training.domain.progression.progression.Progression;
import com.wierzbadev.exerciseengine.training.domain.session.ExerciseSession;
import com.wierzbadev.exerciseengine.training.domain.session.ExerciseSet;
import com.wierzbadev.exerciseengine.training.domain.shared.valueobject.ExerciseName;
import com.wierzbadev.exerciseengine.training.domain.shared.valueobject.Reps;
import com.wierzbadev.exerciseengine.training.domain.shared.valueobject.Weight;
import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor //TODO change to 'PlanExercise'
public class Exercise {
    private final Long id;

    private final Long exerciseDefinitionId;

    private Weight load;
    private Reps reps;
    private final int sets;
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

    public void updateFromSession(ExerciseSession session) {
        ExerciseSet last = session.sets()
                .get(session.sets().size() -1);

        this.load = last.weight();
        this.reps = last.reps();
    }
}
