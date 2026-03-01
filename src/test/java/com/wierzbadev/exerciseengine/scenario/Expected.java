package com.wierzbadev.exerciseengine.scenario;

public record Expected(
        String decision,
        double nextLoad,
        int nextReps
) {
}
