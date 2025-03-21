package com.pragma.microserviceHouse.adapters.driven.jpa.mysql.exception;

public class InvalidDataException extends RuntimeException {
    public InvalidDataException(String message) {
        super(message);
    }
}