package com.wierzbadev.exerciseengine.exercise.domain;

import com.wierzbadev.exerciseengine.exercise.domain.valueobject.Rpe;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class ExerciseHistoryTest {

    @Test
    void shouldDetectedRepeatedHighFatigue() {
        ExerciseSet set = new ExerciseSet(
                null,
                null,
                new Rpe(9.5),
                false,
                FailureType.NONE
        );

        ExerciseSession session1 =
                new ExerciseSession(1L, 1, List.of(set));
        ExerciseSession session2 =
                new ExerciseSession(1L, 1, List.of(set));
        ExerciseHistory history
                = new ExerciseHistory(1L, List.of(session1, session2));

        assertTrue(history.hasRepeatedHighFatigue());
    }
}