package com.pragma.microserviceHouse.adapters.driven.jpa.mysql.exception;

public class LocationAlreadyExistsException extends RuntimeException {
    public LocationAlreadyExistsException(String message) {
        super(message);
    }
}
