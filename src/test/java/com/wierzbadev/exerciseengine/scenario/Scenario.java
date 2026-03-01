package com.wierzbadev.exerciseengine.scenario;

import java.util.List;

public record Scenario(
        String name,
        Template template,
        InitialState initialState,
        List<SessionSet> session,
        Expected expected
) {
}