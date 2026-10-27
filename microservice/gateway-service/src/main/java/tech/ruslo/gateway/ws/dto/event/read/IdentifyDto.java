package tech.ruslo.gateway.ws.dto.event.read;

import com.fasterxml.jackson.annotation.JsonTypeName;

@JsonTypeName("IDENTIFY")
public record IdentifyDto(String token) implements ReadEvent {
    private static final String EVENT_TYPE = "IDENTIFY";

    @Override
    public String getType() {
        return EVENT_TYPE;
    }
}