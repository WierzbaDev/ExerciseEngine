package com.wierzbadev.exerciseengine.scenario;

public record Template(
        int repRangeMin,
        int repRangeMax,
        int sets,
        double increment,
        String progressionType
) {}
