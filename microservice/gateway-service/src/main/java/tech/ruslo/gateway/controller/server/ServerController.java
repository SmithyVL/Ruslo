package tech.ruslo.gateway.controller.server;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import tech.ruslo.server.dto.ServerClient;
import tech.ruslo.server.dto.ServerDto;

import java.util.List;

@Tag(name = "ServerController", description = "REST API контроллер для работы с серверами пользователей")
@RequiredArgsConstructor
@RestController
@RequestMapping("/servers")
public class ServerController implements ServerClient {
    private final ServerHandler serverHandler;

    @Operation(summary = "Сохранить сервер")
    @PostMapping
    @Override
    public ServerDto save(@RequestBody ServerDto serverDto) {
        return serverHandler.saveServer(serverDto);
    }

    @Operation(summary = "Найти серверы пользователя")
    @PostMapping("/users")
    @Override
    public List<ServerDto> findUserServers(@RequestParam long userId) {
        return serverHandler.findUserServers(userId);
    }
}