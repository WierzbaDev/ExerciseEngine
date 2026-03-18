package com.wierzbadev.exerciseengine.training.domain;

import com.wierzbadev.exerciseengine.training.domain.session.ExerciseHistory;
import com.wierzbadev.exerciseengine.training.domain.session.ExerciseSession;
import com.wierzbadev.exerciseengine.training.domain.session.ExerciseSet;
import com.wierzbadev.exerciseengine.training.domain.shared.FailureType;
import com.wierzbadev.exerciseengine.training.domain.shared.valueobject.Rpe;
import org.junit.jupiter.api.Test;

import java.time.LocalDateTime;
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
                new ExerciseSession(1L, 1L, 1, List.of(set), LocalDateTime.now());
        ExerciseSession session2 =
                new ExerciseSession(1L, 1L, 1, List.of(set), LocalDateTime.now());
        ExerciseHistory history
                = new ExerciseHistory(1L, List.of(session1, session2));

        assertTrue(history.hasRepeatedHighFatigue());
    }
}