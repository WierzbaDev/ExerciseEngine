package com.wierzbadev.exerciseengine.terms.infrastructure.config;

import com.wierzbadev.exerciseengine.terms.application.CreateTermsUseCase;
import com.wierzbadev.exerciseengine.terms.application.command.CreateTermsCommand;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Component;

@Component
@Profile("!prod && !test")
@RequiredArgsConstructor
@Slf4j
public class DevTermsInitializer implements CommandLineRunner {

    private final CreateTermsUseCase useCase;

    @Override
    public void run(String... args) throws Exception {

        useCase.execute(
                new CreateTermsCommand(
                        1,
                        "Dev terms"
                )
        );
        log.info("Dev terms initialization complete");
    }
}
