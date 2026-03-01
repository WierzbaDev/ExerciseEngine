package com.wierzbadev.exerciseengine.training.infrastructure.controller.plantemplate;

import com.wierzbadev.exerciseengine.training.application.trainingplan.command.CreateTrainingPlanCommand;
import com.wierzbadev.exerciseengine.training.application.trainingplan.CreateTrainingPlanUseCase;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/plan-templates")
public class PlanTemplateController {

    private final CreateTrainingPlanUseCase useCase;

    @PostMapping
    public ResponseEntity<Long> createTrainingPlan(@RequestBody CreateTrainingPlanRequest request) {

        CreateTrainingPlanCommand command = new CreateTrainingPlanCommand(
                request.name(),
                request.goal(),
                request.level(),
                request.profile(),
                request.splitType(),
                request.sessionPerWeek(),
                request.minMinutes(),
                request.maxMinutes(),
                request.cycleLengthWeeks(),
                request.requiredEquipments(),
                request.exercises()
        );

        return ResponseEntity.ok(useCase.execute(command));
    }
}
