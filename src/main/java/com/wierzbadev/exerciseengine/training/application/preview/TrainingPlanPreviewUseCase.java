package com.wierzbadev.exerciseengine.training.application.preview;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
@Slf4j
public class TrainingPlanPreviewUseCase {

    private final WorkoutPreviewQueryRepository repository;

    @Transactional(readOnly = true)
    public TrainingPlanPreviewResponse execute(String keycloakId) {
        return repository.findByKeycloakId(keycloakId);
    }
}
