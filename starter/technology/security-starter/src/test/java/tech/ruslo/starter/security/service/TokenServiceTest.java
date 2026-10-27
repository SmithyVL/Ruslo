package tech.ruslo.starter.security.service;

import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import tech.ruslo.starter.security.properties.JwtProperties;

import java.time.Duration;

import static org.assertj.core.api.Assertions.assertThat;

class TokenServiceTest {
    private static final String KEY = "test-secret-key-very-strong-32-bytes!!!!";
    private static final String ISSUER = "Ruslo";

    private final JwtProperties jwtProperties = new JwtProperties(ISSUER, KEY, Duration.ofHours(1));
    private final TokenService tokenService = new TokenService(jwtProperties);

    @Nested
    class generateToken {
        @Test
        void valid_username_and_user_id_when_generates_then_creates_token() {
            var token = tokenService.generateToken("smithy", 42L);

            var username = tokenService.extractUsername(token);
            var userId = tokenService.extractUserId(token);

            assertThat(username).isEqualTo("smithy");
            assertThat(userId).isEqualTo(42L);
        }
    }

    @Nested
    class isValidToken {
        @Test
        void valid_token_when_validates_then_returns_true() {
            var token = tokenService.generateToken("smithy", 42L);

            assertThat(tokenService.isValidToken(token)).isTrue();
        }

        @Test
        void invalid_token_when_validates_then_returns_false() {
            assertThat(tokenService.isValidToken("invalid.token.here")).isFalse();
        }

        @Test
        void null_token_when_validates_then_returns_false() {
            assertThat(tokenService.isValidToken(null)).isFalse();
        }
    }

    @Nested
    class IsValid {
        @Test
        void matching_username_when_validates_then_returns_true() {
            var token = tokenService.generateToken("smithy", 42L);

            assertThat(tokenService.isValid(token, "smithy")).isTrue();
        }

        @Test
        void non_matching_username_when_validates_then_returns_false() {
            var token = tokenService.generateToken("smithy", 42L);

            assertThat(tokenService.isValid(token, "other")).isFalse();
        }
    }

    @Nested
    class ExtractUserId {
        @Test
        void valid_token_when_extracts_user_id_then_returns_correct_id() {
            var token = tokenService.generateToken("smithy", 99L);

            assertThat(tokenService.extractUserId(token)).isEqualTo(99L);
        }
    }

    @Nested
    class extractUsername {
        @Test
        void valid_token_when_extracts_username_then_returns_correct_username() {
            var token = tokenService.generateToken("testuser", 1L);

            assertThat(tokenService.extractUsername(token)).isEqualTo("testuser");
        }
    }
}
