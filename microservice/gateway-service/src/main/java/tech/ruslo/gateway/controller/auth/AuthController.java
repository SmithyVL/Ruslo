package tech.ruslo.gateway.controller.auth;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.security.SecurityRequirements;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import tech.ruslo.gateway.controller.auth.dto.*;

@Tag(name = "AuthController", description = "REST API контроллер для работы с авторизацией пользователей")
@RequiredArgsConstructor
@RestController
@RequestMapping("/auth")
public class AuthController {
    private final AuthHandler authHandler;

    @SecurityRequirements
    @Operation(summary = "Зарегистрировать нового пользователя")
    @PostMapping("/sign-up")
    public TokenDto signUp(@Valid @RequestBody SignUpDto signUpDto) {
        return authHandler.signUp(signUpDto);
    }

    @SecurityRequirements
    @Operation(summary = "Авторизовать существующего пользователя")
    @PostMapping("/sign-in")
    public TokenDto signIn(@Valid @RequestBody SignInDto signInDto) {
        return authHandler.signIn(signInDto);
    }

    @SecurityRequirements
    @Operation(summary = "Проверить уникальность вводимого имени нового пользователя")
    @PostMapping("/unique-username")
    public BooleanDto isUniqueUsername(@Valid @RequestBody UsernameDto usernameDto) {
        return authHandler.isUniqueUsername(usernameDto);
    }
}