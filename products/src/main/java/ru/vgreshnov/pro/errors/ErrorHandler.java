package ru.vgreshnov.pro.errors;

import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class ErrorHandler {
    @ExceptionHandler
    public ErrorResponse handlerErrorUser(ErrorUser e) {
        return new ErrorResponse("Error", e.getMessage());
    }
}
