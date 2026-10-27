package tech.ruslo.server.service.server;

import tech.ruslo.server.database.entity.Server;

import java.util.List;

public interface ServerService {
    Server saveServer(Server server);

    List<Server> findUserServers(long userId);
}