package tech.ruslo.gateway.exception;

import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import org.springframework.http.HttpStatus;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.web.client.HttpClientErrorException;

import static org.assertj.core.api.Assertions.assertThat;

class GatewayControllerAdviceTest {
    private final GatewayControllerAdvice advice = new GatewayControllerAdvice();

    @Nested
    class HandleClientError {
        @Test
        void given_not_found_exception_when_handles_client_error_then_returns_404() {
            var ex = new HttpClientErrorException(HttpStatus.NOT_FOUND);
            var response = advice.handleClientError(ex);

            assertThat(response.getStatusCode()).isEqualTo(HttpStatus.NOT_FOUND);
        }

        @Test
        void given_unauthorized_exception_when_handles_client_error_then_returns_401() {
            var ex = new HttpClientErrorException(HttpStatus.UNAUTHORIZED);
            var response = advice.handleClientError(ex);

            assertThat(response.getStatusCode()).isEqualTo(HttpStatus.UNAUTHORIZED);
        }

        @Test
        void given_conflict_exception_when_handles_client_error_then_returns_409() {
            var ex = new HttpClientErrorException(HttpStatus.CONFLICT);
            var response = advice.handleClientError(ex);

            assertThat(response.getStatusCode()).isEqualTo(HttpStatus.CONFLICT);
        }

        @Test
        void given_other_client_error_when_handles_then_returns_400() {
            var ex = new HttpClientErrorException(HttpStatus.BAD_REQUEST);
            var response = advice.handleClientError(ex);

            assertThat(response.getStatusCode()).isEqualTo(HttpStatus.BAD_REQUEST);
        }
    }

    @Nested
    class HandleAccessDenied {
        @Test
        void given_access_denied_exception_when_handles_then_returns_401() {
            var ex = new AccessDeniedException("Access denied");
            var response = advice.handleAccessDenied(ex);

            assertThat(response.getStatusCode()).isEqualTo(HttpStatus.UNAUTHORIZED);
            assertThat(response.getBody().getDetail()).isEqualTo("Access denied");
        }
    }
}
