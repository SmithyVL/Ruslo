package tech.ruslo.gateway.controller.server;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import tech.ruslo.server.dto.ServerClient;
import tech.ruslo.server.dto.ServerDto;

import java.util.List;

@RequiredArgsConstructor
@Service
public class ServerHandler {
    private final ServerClient serverClient;

    public ServerDto saveServer(ServerDto serverDto) {
        return serverClient.save(serverDto);
    }

    public List<ServerDto> findUserServers(long userId) {
        return serverClient.findUserServers(userId);
    }
}