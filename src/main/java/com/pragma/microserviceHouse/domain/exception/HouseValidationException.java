package com.pragma.microserviceHouse.domain.exception;

public class HouseValidationException extends RuntimeException {

    public HouseValidationException(String message) {
        super(message);
    }
}
