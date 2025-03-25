package com.pragma.microserviceHouse.adapters.driven.jpa.mysql.exception;

public class NoDataFoundException extends RuntimeException {
    public NoDataFoundException() {
        super("No se encontraron datos.");
    }

    public NoDataFoundException(String message) {
        super(message);
    }
}
