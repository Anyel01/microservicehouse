package com.pragma.microserviceHouse.domain.exception;

public class FieldLengthExceededException extends RuntimeException {
    public FieldLengthExceededException(String message) {
        super(message);
    }
}
