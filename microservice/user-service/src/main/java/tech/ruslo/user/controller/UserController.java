package tech.ruslo.user.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import tech.ruslo.user.dto.UserClient;
import tech.ruslo.user.dto.UserDto;

@Tag(name = "UserController", description = "REST API контроллер для работы с пользователями")
@RequiredArgsConstructor
@RestController
@RequestMapping("/users")
public class UserController implements UserClient {
    private final UserHandler userHandler;

    @Operation(summary = "Сохранить пользователя")
    @PostMapping
    @Override
    public UserDto save(@RequestBody UserDto userDto) {
        return userHandler.save(userDto);
    }

    @Operation(summary = "Получить пользователя по имени")
    @GetMapping
    @Override
    public UserDto find(@RequestParam String username) {
        return userHandler.find(username);
    }
}