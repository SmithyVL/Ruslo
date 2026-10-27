package tech.ruslo.server.exception;

import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.HttpStatus;
import tech.ruslo.core.exceptions.NotFoundException;

import static org.assertj.core.api.Assertions.assertThat;

class ServerControllerAdviceTest {
    private final ServerControllerAdvice advice = new ServerControllerAdvice();

    @Nested
    class HandleNotFound {
        @Test
        void not_found_exception_when_handles_then_returns_404() {
            var ex = new NotFoundException("Server not found");
            var response = advice.handleNotFound(ex);

            assertThat(response.getStatusCode()).isEqualTo(HttpStatus.NOT_FOUND);
            assertThat(response.getBody().getDetail()).isEqualTo("Server not found");
        }
    }

    @Nested
    class HandleConflict {
        @Test
        void conflict_exception_when_handles_then_returns_409() {
            var ex = new DataIntegrityViolationException("Duplicate key");
            var response = advice.handleConflict(ex);

            assertThat(response.getStatusCode()).isEqualTo(HttpStatus.CONFLICT);
            assertThat(response.getBody().getDetail()).isEqualTo("Duplicate key");
        }
    }
}
