package com.wierzbadev.exerciseengine;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableScheduling;

@EnableScheduling
@SpringBootApplication
public class ExerciseEngineApplication {

    public static void main(String[] args) {
        SpringApplication.run(ExerciseEngineApplication.class, args);
    }

}
