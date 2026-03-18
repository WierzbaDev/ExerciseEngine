package com.wierzbadev.exerciseengine.training.infrastructure.config;

import com.wierzbadev.exerciseengine.common.shared.UserDataCleaner;
import com.wierzbadev.exerciseengine.training.infrastructure.persistence.repository.SpringJpaTrainingPlan;
import com.wierzbadev.exerciseengine.training.infrastructure.persistence.repository.SpringUserProfileRepository;
import com.wierzbadev.exerciseengine.training.infrastructure.persistence.repository.SpringUserWorkoutScheduleRepository;
import com.wierzbadev.exerciseengine.training.infrastructure.persistence.repository.SpringWorkoutSessionRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Slf4j
@Service
@RequiredArgsConstructor
public class DeleteUserUseCase implements UserDataCleaner {

    private final SpringWorkoutSessionRepository workoutSessionRepository;
    private final SpringJpaTrainingPlan trainingPlanRepository;
    private final SpringUserWorkoutScheduleRepository scheduleRepository;
    private final SpringUserProfileRepository userProfileRepository;

    @Transactional
    @Override
    public void deleteByKeycloakId(String keycloakId) {

        log.info("Deleting user data for keycloakId={}", keycloakId);


        workoutSessionRepository.deleteByKeycloakId(keycloakId);

        // 2️⃣ plan → cascade usuwa exercise_states
        trainingPlanRepository.deleteByKeycloakId(keycloakId);

        // 3️⃣ schedule (osobna tabela)
        scheduleRepository.deleteByKeycloakId(keycloakId);

        // 4️⃣ profil na końcu
        userProfileRepository.deleteByKeycloakId(keycloakId);

        log.info("User data deleted for keycloakId={}", keycloakId);
    }
}
