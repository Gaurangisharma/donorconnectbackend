package org.donnerconnect.donnerconnectapp.exceptions;

import jakarta.persistence.criteria.CriteriaBuilder;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.client.HttpClientErrorException;

@RestControllerAdvice
public class GlobalExceptionHandler {
    @ExceptionHandler(InvalidEmailException.class)
    public ResponseEntity<String> emailExceptionResponseEntity(InvalidEmailException ex){
        return ResponseEntity
                .status(HttpStatus.BAD_REQUEST)
                .body(ex.message);
    }
    @ExceptionHandler(WeakPasswordException.class)
    public ResponseEntity<String> weakPasswordResponseEntity(WeakPasswordException ex){
        return ResponseEntity
                .status(HttpStatus.BAD_REQUEST)
                .body(ex.message);
    }
    @ExceptionHandler(UserAlreadyExistsException.class)
    public ResponseEntity<String> duplicateUserResponseEntity(UserAlreadyExistsException ex){
        return ResponseEntity
                .status(HttpStatus.CONFLICT)
                .body(ex.message);
    }
}
