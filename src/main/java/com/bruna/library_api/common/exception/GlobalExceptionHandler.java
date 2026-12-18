package com.bruna.library_api.common.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice //allows to create a class that observes and treat exceptions
public class GlobalExceptionHandler {

    @ExceptionHandler(ResourceNotFoundException.class) //points which exception the method should treat
    public ResponseEntity<String> resourceNotFound (ResourceNotFoundException err){
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(err.getMessage());
    }

    @ExceptionHandler(BusinessException.class)
    public ResponseEntity<String> businessException(BusinessException err){
        return ResponseEntity.badRequest().body(err.getMessage());
    }
}
