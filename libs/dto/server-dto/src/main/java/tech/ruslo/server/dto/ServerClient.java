package tech.ruslo.server.dto;

import java.util.List;

public interface ServerClient {
    ServerDto save(ServerDto server);

    List<ServerDto> findUserServers(long userId);
}