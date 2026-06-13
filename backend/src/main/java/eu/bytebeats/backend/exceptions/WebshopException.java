package eu.bytebeats.backend.exceptions;

import org.springframework.http.HttpStatus;

public class WebshopException extends Exception {

    HttpStatus statusCode;

    public WebshopException(String message, HttpStatus statusCode) {
        super(message);
        this.statusCode = statusCode;
    }

    @Override
    public String getMessage() {
        return super.getMessage();
    }

    public HttpStatus getStatusCode() {
        return statusCode;
    }
}
