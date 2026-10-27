package tech.ruslo.gateway.security.access;

import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import tech.ruslo.starter.security.properties.JwtProperties;
import tech.ruslo.starter.security.service.TokenService;

import java.time.Duration;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class AccessServiceTest {
    private final PasswordEncoder encoder = new BCryptPasswordEncoder();
    private final TokenService tokenService = new TokenService(
            new JwtProperties("Ruslo", "test-secret-key-very-strong-32-bytes!!!!", Duration.ofHours(1))
    );
    private final AccessService accessService = new AccessService(tokenService, encoder);

    @Nested
    class ValidatePassword {
        @Test
        void given_correct_password_when_checks_then_does_not_throw() {
            var hashed = encoder.encode("correct");

            accessService.checkPassword("correct", hashed);
        }

        @Test
        void given_wrong_password_when_checks_then_throws_access_denied() {
            var hashed = encoder.encode("correct");

            assertThatThrownBy(() -> accessService.checkPassword("wrong", hashed))
                    .isInstanceOf(org.springframework.security.access.AccessDeniedException.class);
        }
    }

    @Nested
    class HashPassword {
        @Test
        void given_plain_password_when_encodes_then_returns_hash() {
            var encoded = accessService.encodePassword("password");

            assertThat(encoded).isNotBlank();
            assertThat(encoded).doesNotContain("password");
        }
    }

    @Nested
    class CreateToken {
        @Test
        void given_valid_user_when_generates_token_then_returns_jwt() {
            var token = accessService.generateToken("smithy", 42L);

            assertThat(token).isNotBlank();
            assertThat(tokenService.isValidToken(token)).isTrue();
            assertThat(tokenService.extractUsername(token)).isEqualTo("smithy");
            assertThat(tokenService.extractUserId(token)).isEqualTo(42L);
        }
    }
}
