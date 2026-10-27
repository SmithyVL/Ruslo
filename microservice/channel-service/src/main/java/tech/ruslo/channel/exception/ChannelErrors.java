package tech.ruslo.channel.exception;

import lombok.Getter;
import lombok.RequiredArgsConstructor;

@Getter
@RequiredArgsConstructor
public enum ChannelErrors {
    MESSAGE_NOT_FOUND("Message not found! (%s)");

    private final String template;

    public String format(Object... args) {
        return template.formatted(args);
    }
}