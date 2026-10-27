package tech.ruslo.user.exception;

import lombok.Getter;
import lombok.RequiredArgsConstructor;

@Getter
@RequiredArgsConstructor
public enum UserErrors {
    USER_ALREADY_EXISTS("User (%s) is exists!"),
    USER_NOT_FOUND("User (%s) not found!");

    private final String template;

    public String format(Object... args) {
        return template.formatted(args);
    }
}