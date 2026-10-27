package tech.ruslo.server.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import tech.ruslo.server.dto.ServerDto;
import tech.ruslo.server.mapper.ServerMapper;
import tech.ruslo.server.service.server.ServerService;

import java.util.List;

@RequiredArgsConstructor
@Service
public class ServerHandler {
    private final ServerService serverService;

    public ServerDto save(ServerDto server) {
        return ServerMapper.toDto(serverService.saveServer(ServerMapper.toEntity(server)));
    }

    public List<ServerDto> findUserServers(long userId) {
        return serverService.findUserServers(userId).stream()
                .map(ServerMapper::toDto)
                .toList();
    }
}