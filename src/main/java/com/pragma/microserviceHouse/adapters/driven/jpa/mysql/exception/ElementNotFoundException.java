package com.pragma.microserviceHouse.adapters.driven.jpa.mysql.exception;

public class ElementNotFoundException extends RuntimeException {

    public ElementNotFoundException() {
        super("El elemento no fue encontrado.");
    }

    public ElementNotFoundException(String message) {
        super(message);
    }

    public ElementNotFoundException(String message, Throwable cause) {
        super(message, cause);
    }

    public ElementNotFoundException(Throwable cause) {
        super(cause);
    }
}
