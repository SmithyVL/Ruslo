package tech.ruslo.starter.security.jwt;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import org.springframework.security.core.context.SecurityContextHolder;
import tech.ruslo.starter.security.config.properties.SecurityProperties;
import tech.ruslo.starter.security.properties.JwtProperties;
import tech.ruslo.starter.security.service.TokenService;

import java.io.IOException;
import java.time.Duration;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.*;

class JwtAuthenticationFilterTest {
    private static final String KEY = "test-secret-key-very-strong-32-bytes!!!!";

    private final TokenService tokenService = new TokenService(
            new JwtProperties("Ruslo", KEY, Duration.ofHours(1))
    );

    private final JwtAuthenticationFilter createFilter(List<String> permitAllPaths) {
        var properties = new SecurityProperties(permitAllPaths);
        return new JwtAuthenticationFilter(tokenService, properties);
    }

    @Nested
    class doFilterInternal {
        @Test
        void no_authorization_header_when_filters_then_returns_401() throws ServletException, IOException {
            var request = mock(HttpServletRequest.class);
            var response = mock(HttpServletResponse.class);
            var chain = mock(FilterChain.class);
            when(request.getHeader("Authorization")).thenReturn(null);

            createFilter(List.of("/auth/**")).doFilter(request, response, chain);

            verify(response).setStatus(401);
        }

        @Test
        void non_bearer_header_when_filters_then_returns_401() throws ServletException, IOException {
            var request = mock(HttpServletRequest.class);
            var response = mock(HttpServletResponse.class);
            var chain = mock(FilterChain.class);
            when(request.getHeader("Authorization")).thenReturn("Basic dXNlcjpwYXNz");

            createFilter(List.of("/auth/**")).doFilter(request, response, chain);

            verify(response).setStatus(401);
        }

        @Test
        void invalid_token_when_filters_then_returns_401() throws ServletException, IOException {
            var request = mock(HttpServletRequest.class);
            var response = mock(HttpServletResponse.class);
            var chain = mock(FilterChain.class);
            when(request.getHeader("Authorization")).thenReturn("Bearer invalid.token");

            createFilter(List.of("/auth/**")).doFilter(request, response, chain);

            verify(response).setStatus(401);
        }

        @Test
        void valid_token_when_filters_then_sets_authentication() throws ServletException, IOException {
            var request = mock(HttpServletRequest.class);
            var response = mock(HttpServletResponse.class);
            var chain = mock(FilterChain.class);
            var token = tokenService.generateToken("smithy", 42L);
            when(request.getHeader("Authorization")).thenReturn("Bearer " + token);

            createFilter(List.of("/auth/**")).doFilter(request, response, chain);

            var auth = SecurityContextHolder.getContext().getAuthentication();
            assertThat(auth).isNotNull();
            assertThat(auth.getName()).isEqualTo("smithy");
            verify(chain).doFilter(request, response);
        }
    }

    @Nested
    class ShouldNotFilter {
        @Test
        void permit_all_path_when_filters_then_skips_filtering() {
            var filter = createFilter(List.of("/auth/**", "/ws/**"));
            var request = mock(HttpServletRequest.class);
            when(request.getRequestURI()).thenReturn("/auth/sign-in");

            assertThat(filter.shouldNotFilter(request)).isTrue();
        }

        @Test
        void protected_path_when_filters_then_does_not_skip() {
            var filter = createFilter(List.of("/auth/**", "/ws/**"));
            var request = mock(HttpServletRequest.class);
            when(request.getRequestURI()).thenReturn("/channels");

            assertThat(filter.shouldNotFilter(request)).isFalse();
        }
    }
}
