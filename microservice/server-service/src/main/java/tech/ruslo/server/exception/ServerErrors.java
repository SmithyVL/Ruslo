package tech.ruslo.server.exception;

import lombok.Getter;
import lombok.RequiredArgsConstructor;

@Getter
@RequiredArgsConstructor
public enum ServerErrors {
    SERVER_NOT_FOUND("Server (%s) not found!"),
    MEMBER_NOT_FOUND("Member not found!");

    private final String template;

    public String format(Object... args) {
        return template.formatted(args);
    }
}