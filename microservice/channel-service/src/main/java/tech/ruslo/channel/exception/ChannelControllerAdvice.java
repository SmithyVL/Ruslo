package tech.ruslo.channel.exception;

import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ProblemDetail;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import tech.ruslo.core.exceptions.NotFoundException;

@RestControllerAdvice
public class ChannelControllerAdvice {
    @ExceptionHandler(NotFoundException.class)
    public ResponseEntity<ProblemDetail> handleNotFound(NotFoundException ex) {
        return toProblem(ex, HttpStatus.NOT_FOUND);
    }

    @ExceptionHandler(DataIntegrityViolationException.class)
    public ResponseEntity<ProblemDetail> handleConflict(DataIntegrityViolationException ex) {
        return toProblem(ex, HttpStatus.CONFLICT);
    }

    private ResponseEntity<ProblemDetail> toProblem(Exception ex, HttpStatus status) {
        return ResponseEntity.status(status)
                .body(ProblemDetail.forStatusAndDetail(status, ex.getMessage()));
    }
}