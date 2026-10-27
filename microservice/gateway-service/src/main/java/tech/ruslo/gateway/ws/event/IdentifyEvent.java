package tech.ruslo.gateway.ws.event;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import org.springframework.web.socket.WebSocketSession;
import tech.ruslo.gateway.ws.dto.ShortServerDto;
import tech.ruslo.gateway.ws.dto.ShortUserDto;
import tech.ruslo.gateway.ws.dto.event.read.IdentifyDto;
import tech.ruslo.gateway.ws.dto.event.send.ReadyDto;
import tech.ruslo.server.dto.ServerClient;
import tech.ruslo.server.dto.ServerDto;
import tech.ruslo.starter.security.service.TokenService;
import tech.ruslo.starter.websocket.event.base.BaseEvent;
import tech.ruslo.starter.websocket.storage.UserWebSocketStorage;
import tech.ruslo.user.dto.UserClient;
import tech.ruslo.user.dto.UserDto;
import tools.jackson.databind.json.JsonMapper;

@Component
@RequiredArgsConstructor
public class IdentifyEvent implements BaseEvent {
    private final JsonMapper objectMapper = new JsonMapper();
    private final UserWebSocketStorage wsStorage;
    private final TokenService tokenService;
    private final UserClient userClient;
    private final ServerClient serverClient;

    private static ShortUserDto toShortDto(UserDto userDto) {
        return new ShortUserDto(userDto.id(), userDto.username());
    }

    private static ShortServerDto toShortDto(ServerDto serverDto, long userId) {
        return new ShortServerDto(serverDto.id(), serverDto.name(), userId == serverDto.ownerId());
    }

    @Override
    public boolean match(String message) {
        try {
            objectMapper.readValue(message, IdentifyDto.class);
            return true;
        } catch (Exception e) {
            return false;
        }
    }

    @Override
    public void process(WebSocketSession session, String message) {
        var payload = objectMapper.readValue(message, IdentifyDto.class);
        var username = tokenService.extractUsername(payload.token());
        var user = userClient.find(username);
        wsStorage.addSession(user.id(), session);

        var servers = serverClient.findUserServers(user.id()).stream()
                .map(server -> toShortDto(server, user.id()))
                .toList();

        wsStorage.sendMessage(session, new ReadyDto(toShortDto(user), servers));
    }
}