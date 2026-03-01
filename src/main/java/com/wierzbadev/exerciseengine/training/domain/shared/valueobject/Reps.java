package com.wierzbadev.exerciseengine.training.domain.shared.valueobject;

import com.wierzbadev.exerciseengine.training.domain.exceptions.reps.RepsError;
import com.wierzbadev.exerciseengine.training.domain.exceptions.reps.RepsException;
import lombok.Getter;

@Getter
public class Reps {

    private int reps;

    public Reps(int reps) {
        if (reps < 0 || reps > 30) {
            throw new RepsException(RepsError.INVALID_REPS_RANGE);
        }

        this.reps = reps;
    }

    public void increaseReps(Reps repsIncrement) {
        repsValidator(repsIncrement);
        reps += repsIncrement.getReps();
    }

    public void setMinReps(Reps minReps) {
        repsValidator(minReps);
        reps = minReps.getReps();
    }

    public boolean isGreaterOrEqual(Reps maxReps) {
        repsValidator(maxReps);
        return reps >= maxReps.getReps();
    }

    private void repsValidator(Reps reps) {
        if (reps == null) {
            throw new RepsException(RepsError.NOT_NULL);
        }

        if (reps.getReps() < 0 || reps.getReps() > 30) {
            throw new RepsException(RepsError.INVALID_REPS_RANGE);
        }
    }
}
