package com.wierzbadev.exerciseengine.training.domain.exceptions.userprofile;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public class UserProfileException extends RuntimeException {
    private final UserProfileError error;
}
