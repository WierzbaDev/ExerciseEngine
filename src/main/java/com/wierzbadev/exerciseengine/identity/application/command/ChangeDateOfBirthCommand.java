package com.wierzbadev.exerciseengine.identity.application.command;

import java.time.LocalDate;

public record ChangeDateOfBirthCommand(LocalDate newDate) {
}
