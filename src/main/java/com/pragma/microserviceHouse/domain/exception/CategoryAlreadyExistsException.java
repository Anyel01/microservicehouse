package com.pragma.microserviceHouse.domain.exception;

public class CategoryAlreadyExistsException extends RuntimeException {
  public CategoryAlreadyExistsException() {
    super("La categoría ya existe");
  }
}
