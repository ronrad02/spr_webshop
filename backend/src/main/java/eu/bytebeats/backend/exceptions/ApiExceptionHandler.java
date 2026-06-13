package eu.bytebeats.backend.exceptions;

import jakarta.servlet.http.HttpServletRequest;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

@ControllerAdvice
public class ApiExceptionHandler {

    @ExceptionHandler(WebshopException.class)
    public ResponseEntity<ErrorInfo> handleErrors(HttpServletRequest request, WebshopException exception) {
        return new ResponseEntity<>(new ErrorInfo(exception.getMessage(), request.getRequestURI()), exception.getStatusCode());
    }

    @ExceptionHandler(WebshopException.class)
    public ResponseEntity<ErrorInfo> handleErrors(HttpServletRequest request, IdNotFoundException exception) {
        return new ResponseEntity<>(new ErrorInfo(exception.getMessage(), request.getRequestURI()), exception.getStatusCode());
    }

    @ExceptionHandler(Throwable.class)
    public ResponseEntity<ErrorInfo> handleErrors(HttpServletRequest request, Exception exception) {

        return new ResponseEntity<>(
                new ErrorInfo(exception.getMessage() != null ? exception.getMessage() : "An error occurred", request.getRequestURI()),
                HttpStatus.INTERNAL_SERVER_ERROR
        );
    }

}
