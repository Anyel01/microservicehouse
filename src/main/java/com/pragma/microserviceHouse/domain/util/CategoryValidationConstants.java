package com.pragma.microserviceHouse.domain.util;

public class CategoryValidationConstants {

    public static final int NAME_MAX_LENGTH = 50;
    public static final int DESCRIPTION_MAX_LENGTH = 90;

    public static final String EMPTY_FIELDS_ERROR = "El campo nombre o descripción de la categoría es obligatorio.";
    public static final String FIELD_LENGTH_EXCEEDED_ERROR = "La longitud de los campos nombre o descripción se ha excedido.";


    private CategoryValidationConstants() {
        // Clase utilitaria, evitar instancias
    }
}
