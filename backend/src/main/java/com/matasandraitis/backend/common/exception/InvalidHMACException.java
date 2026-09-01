package com.matasandraitis.backend.common.exception;

public class InvalidHMACException extends RuntimeException {

    public InvalidHMACException(String message) {
        super(message);
    }
}
