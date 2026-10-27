package tech.ruslo.gateway.ws.dto.event.read;

public sealed interface ReadEvent permits IdentifyDto {
    String getType();
}