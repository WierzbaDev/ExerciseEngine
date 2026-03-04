package com.wierzbadev.exerciseengine.identity.domain;

import com.wierzbadev.exerciseengine.identity.domain.valueobject.*;
import lombok.AccessLevel;
import lombok.AllArgsConstructor;
import lombok.Getter;

import java.time.LocalDate;

@Getter
@AllArgsConstructor(access = AccessLevel.PRIVATE)
public class User {
    private final UserId id;
    private final String keycloakId;

    private final Email email;
    private Username username;

    private DateOfBirth dateOfBirth;
    private UserStatus status;

    public void block() {
        status = UserStatus.BANNED;
    }

    public void activate() {
        status = UserStatus.ACTIVE;
    }

    public void changeUsername(Username newUsername) {
        if (username.areEquals(newUsername)) {
            throw new IllegalArgumentException("New username must be different than current");
        }
        this.username = newUsername;
    }

    public void changeDateOfBirth(LocalDate newDateOfBirth) {
        DateOfBirth obj = new DateOfBirth(newDateOfBirth);

        if (dateOfBirth.isEqual(obj)) {
            throw new IllegalArgumentException("Date of birth must be different than current");
        }

        this.dateOfBirth = new DateOfBirth(newDateOfBirth);
    }

    public static User register(
            String keycloakId,
            String email,
            String username,
            LocalDate dateOfBirth
    ) {
        return new User(
                null,
                keycloakId,
                new Email(email),
                new Username(username),
                new DateOfBirth(dateOfBirth),
                UserStatus.ACTIVE
        );
    }

    public static User build(
            UserId userId,
            String keycloakId,
            Email email,
            Username username,
            DateOfBirth dateOfBirth,
            UserStatus status
    ) {
        return new User(
                userId,
                keycloakId,
                email,
                username,
                dateOfBirth,
                status
        );
    }
}
