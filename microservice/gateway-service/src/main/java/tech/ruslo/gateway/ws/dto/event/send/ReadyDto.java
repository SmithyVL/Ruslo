package tech.ruslo.gateway.ws.dto.event.send;

import tech.ruslo.gateway.ws.dto.ShortServerDto;
import tech.ruslo.gateway.ws.dto.ShortUserDto;

import java.util.List;

public record ReadyDto(ShortUserDto user, List<ShortServerDto> servers) {
}