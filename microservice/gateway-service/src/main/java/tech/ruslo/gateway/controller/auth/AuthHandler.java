package tech.ruslo.gateway.controller.auth;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.web.client.HttpClientErrorException.NotFound;
import tech.ruslo.gateway.controller.auth.dto.*;
import tech.ruslo.gateway.security.access.AccessService;
import tech.ruslo.user.dto.UserClient;
import tech.ruslo.user.dto.UserDto;

@RequiredArgsConstructor
@Service
public class AuthHandler {
    private final UserClient userClient;
    private final AccessService accessService;

    public TokenDto signUp(SignUpDto signUpDto) {
        var password = accessService.encodePassword(signUpDto.password());
        var userDto = new UserDto(null, signUpDto.username(), password, null);
        return createUserToken(userClient.save(userDto));
    }

    public TokenDto signIn(SignInDto signInDto) {
        var userDto = userClient.find(signInDto.username());
        accessService.checkPassword(signInDto.password(), userDto.passwordHash());
        return createUserToken(userDto);
    }

    public BooleanDto isUniqueUsername(UsernameDto usernameDto) {
        try {
            userClient.find(usernameDto.username());
            return new BooleanDto(false);
        } catch (NotFound ex) {
            return new BooleanDto(true);
        }
    }

    private TokenDto createUserToken(UserDto userDto) {
        return new TokenDto(accessService.generateToken(userDto.username(), userDto.id()));
    }
}