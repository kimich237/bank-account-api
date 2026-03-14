package com.kimich.banck_account.exceptions;

import java.time.Instant;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class RestControllerException {
    
    @ExceptionHandler(NotFoundApiException.class)
    public ResponseEntity<ErrorApiResponse> handleException(NotFoundApiException ex ){    
        var err = new ErrorApiResponse(ex.getMessage(), HttpStatus.NOT_FOUND.value(), Instant.now()); 
        return new ResponseEntity<>(err, HttpStatus.NOT_FOUND);
    }
 
}
