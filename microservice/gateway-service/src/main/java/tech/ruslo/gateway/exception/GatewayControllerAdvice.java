package tech.ruslo.gateway.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ProblemDetail;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.client.HttpClientErrorException;

import static org.springframework.http.HttpStatus.*;

@RestControllerAdvice
public class GatewayControllerAdvice {
    @ExceptionHandler({HttpClientErrorException.NotFound.class, HttpClientErrorException.class})
    public ResponseEntity<ProblemDetail> handleClientError(HttpClientErrorException ex) {
        var status = ex.getStatusCode();
        if (status == NOT_FOUND) {
            return toProblem(ex, NOT_FOUND);
        }
        if (status == UNAUTHORIZED) {
            return toProblem(ex, UNAUTHORIZED);
        }
        if (status == CONFLICT) {
            return toProblem(ex, CONFLICT);
        }
        return toProblem(ex, HttpStatus.BAD_REQUEST);
    }

    @ExceptionHandler(AccessDeniedException.class)
    public ResponseEntity<ProblemDetail> handleAccessDenied(AccessDeniedException ex) {
        return toProblem(ex, UNAUTHORIZED);
    }

    private ResponseEntity<ProblemDetail> toProblem(Exception ex, HttpStatus status) {
        return ResponseEntity.status(status)
                .body(ProblemDetail.forStatusAndDetail(status, ex.getMessage()));
    }
}