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
public class Exercise {

    private final Long id;

    private final Long exerciseDefinitionId;

    private final int dayIndex;

    private Weight load;
    private Reps reps;

    private final int sets;

    private final Progression progression;

    private final Weight incrementLoad;

    private final Reps repsIncrement;

    private final Reps repRangeMin;

    private final Reps repRangeMax;

    public Exercise(
            Long id,
            Long exerciseDefinitionId,
            int dayIndex,
            Weight load,
            Reps reps,
            int sets,
            Progression progression,
            Weight incrementLoad,
            Reps repsIncrement,
            Reps repRangeMin,
            Reps repRangeMax
    ) {

        this.id = id;
        this.exerciseDefinitionId = exerciseDefinitionId;
        this.dayIndex = dayIndex;
        this.load = load;
        this.reps = reps;
        this.sets = sets;
        this.progression = progression;
        this.incrementLoad = incrementLoad;
        this.repsIncrement = repsIncrement;
        this.repRangeMin = repRangeMin;
        this.repRangeMax = repRangeMax;
    }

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
                .get(session.sets().size() - 1);

        this.load = last.weight();
        this.reps = last.reps();
    }
}
