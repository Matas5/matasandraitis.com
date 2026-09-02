package com.matasandraitis.backend.common.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice // “These exception handlers apply across all REST controllers.” Jei exceptionas kazkur kitur - nepagaut gali
public class GlobalExceptionHandler {

    @ExceptionHandler(InvalidHMACException.class)
    public ResponseEntity<String> handleInvalidHMACException(InvalidHMACException e) {
        return new ResponseEntity<String>("HMAC fingerprints didn't match, the correct:"+ e, HttpStatus.UNAUTHORIZED);
    }

    @ExceptionHandler(InvalidHealthPointDTOException.class)
    public ResponseEntity<String> handleInvalidHealthPointDTOException(InvalidHealthPointDTOException e) {
        return new ResponseEntity<String>("Invalid health point", HttpStatus.BAD_REQUEST);
    }

    @ExceptionHandler(DatabaseDeletionException.class)
    public ResponseEntity<String> handleDatabaseErrorException(DatabaseDeletionException e) {
        return new ResponseEntity<String>("There was an error deleting the database", HttpStatus.INTERNAL_SERVER_ERROR);
    }
}
