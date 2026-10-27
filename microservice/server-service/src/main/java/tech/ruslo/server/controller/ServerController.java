package tech.ruslo.server.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import tech.ruslo.server.dto.ServerClient;
import tech.ruslo.server.dto.ServerDto;

import java.util.List;

@RequiredArgsConstructor
@RestController
@RequestMapping("/servers")
public class ServerController implements ServerClient {
    private final ServerHandler serverHandler;

    @PostMapping
    @Override
    public ServerDto save(@RequestBody ServerDto server) {
        return serverHandler.save(server);
    }

    @GetMapping
    @Override
    public List<ServerDto> findUserServers(@RequestParam long userId) {
        return serverHandler.findUserServers(userId);
    }
}