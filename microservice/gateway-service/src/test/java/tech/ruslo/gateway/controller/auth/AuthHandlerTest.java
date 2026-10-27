package tech.ruslo.gateway.controller.auth;

import lombok.RequiredArgsConstructor;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.test.context.TestConstructor;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.context.junit.jupiter.SpringJUnitConfig;
import org.springframework.web.client.HttpClientErrorException;
import tech.ruslo.gateway.controller.auth.dto.BooleanDto;
import tech.ruslo.gateway.controller.auth.dto.SignInDto;
import tech.ruslo.gateway.controller.auth.dto.SignUpDto;
import tech.ruslo.gateway.controller.auth.dto.UsernameDto;
import tech.ruslo.gateway.security.access.AccessService;
import tech.ruslo.starter.security.service.TokenService;
import tech.ruslo.user.dto.UserClient;
import tech.ruslo.user.dto.UserDto;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import static org.springframework.test.context.TestConstructor.AutowireMode.ALL;

@SpringJUnitConfig(classes = {AuthHandler.class, AccessService.class})
@RequiredArgsConstructor
@TestConstructor(autowireMode = ALL)
class AuthHandlerTest {
    private final AuthHandler authHandler;

    @MockitoBean
    private final UserClient userClient;

    @MockitoBean
    private final TokenService tokenService;

    @MockitoBean
    private final PasswordEncoder passwordEncoder;

    @Nested
    class RegisterUser {
        @Test
        void given_valid_signup_when_registers_then_returns_token() {
            when(passwordEncoder.encode("secret")).thenReturn("hash");
            when(tokenService.generateToken("smithy", 7L)).thenReturn("jwt");
            when(userClient.save(any(UserDto.class)))
                    .thenReturn(new UserDto(7L, "smithy", "hash", null));

            var token = authHandler.signUp(new SignUpDto("smithy", "secret"));

            assertThat(token.token()).isEqualTo("jwt");
            verify(userClient).save(new UserDto(null, "smithy", "hash", null));
        }
    }

    @Nested
    class SignIn {
        @Test
        void given_valid_credentials_when_signs_in_then_returns_token() {
            when(userClient.find("smithy"))
                    .thenReturn(new UserDto(7L, "smithy", "hash", null));
            when(passwordEncoder.matches("secret", "hash")).thenReturn(true);
            when(tokenService.generateToken("smithy", 7L)).thenReturn("jwt");

            var token = authHandler.signIn(new SignInDto("smithy", "secret"));

            assertThat(token.token()).isEqualTo("jwt");
            verify(passwordEncoder).matches("secret", "hash");
        }

        @Test
        void given_invalid_password_when_signs_in_then_throws_access_denied() {
            when(userClient.find("smithy"))
                    .thenReturn(new UserDto(7L, "smithy", "hash", null));
            when(passwordEncoder.matches("wrong", "hash")).thenReturn(false);

            assertThatThrownBy(() -> authHandler.signIn(new SignInDto("smithy", "wrong")))
                    .isInstanceOf(org.springframework.security.access.AccessDeniedException.class);
        }
    }

    @Nested
    class CheckUsernameUniqueness {
        @Test
        void given_username_not_exists_when_checks_uniqueness_then_returns_true() {
            when(userClient.find("free"))
                    .thenThrow(HttpClientErrorException.create(org.springframework.http.HttpStatus.NOT_FOUND, "Not Found", null, null, null));

            assertThat(authHandler.isUniqueUsername(new UsernameDto("free")))
                    .isEqualTo(new BooleanDto(true));
        }

        @Test
        void given_username_exists_when_checks_uniqueness_then_returns_false() {
            when(userClient.find("taken")).thenReturn(new UserDto(1L, "taken", "hash", null));

            assertThat(authHandler.isUniqueUsername(new UsernameDto("taken")))
                    .isEqualTo(new BooleanDto(false));
        }

        @Test
        void given_unknown_error_when_checks_uniqueness_then_rethrows() {
            when(userClient.find("boom"))
                    .thenThrow(new HttpClientErrorException(org.springframework.http.HttpStatus.INTERNAL_SERVER_ERROR));

            assertThatThrownBy(() -> authHandler.isUniqueUsername(new UsernameDto("boom")))
                    .isInstanceOf(HttpClientErrorException.class);
        }
    }
}
