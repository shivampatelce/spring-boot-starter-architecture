package com.example.spring_boot_starter_architecture.exception;

import com.example.spring_boot_starter_architecture.util.BaseController;
import com.example.spring_boot_starter_architecture.util.ErrorMessage;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.FieldError;
import org.springframework.web.ErrorResponse;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.context.request.WebRequest;

import javax.naming.AuthenticationException;
import java.util.stream.Collectors;

@RestControllerAdvice
public class GlobalExceptionHandler extends BaseController {

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ErrorResponse> handleValidationErrors(MethodArgumentNotValidException exception, WebRequest webRequest) {
        String error = exception.getBindingResult().getFieldErrors()
                .stream().map(FieldError::getDefaultMessage).collect(Collectors.toList()).get(0);
        return error(error, HttpStatus.BAD_REQUEST, webRequest.getDescription(false));
    }

    @ExceptionHandler(AuthenticationException.class)
    public ResponseEntity<ErrorResponse> handleAuthenticationException(AuthenticationException exception, WebRequest webRequest){
        return error(ErrorMessage.UNAUTHORIZED, HttpStatus.UNAUTHORIZED, webRequest.getDescription(false));
    }

    @ExceptionHandler(RuntimeException.class)
    public ResponseEntity<ErrorResponse> runtimeException(RuntimeException exception, WebRequest webRequest){
        return error(exception.getMessage(), HttpStatus.BAD_REQUEST, webRequest.getDescription(false));
    }
}
