package com.pragma.microserviceHouse.domain.util;

public class LocationValidationConstants {
    private LocationValidationConstants() {}

    // --- Longitudes máximas ---
    public static final int MAX_CITY_NAME_LENGTH = 50;
    public static final int MAX_DEPARTMENT_NAME_LENGTH = 50;
    public static final int MAX_CITY_DESCRIPTION_LENGTH = 120;
    public static final int MAX_DEPARTMENT_DESCRIPTION_LENGTH = 120;

    // --- Mensajes de error ---
    public static final String CITY_REQUIRED = "La ciudad no puede estar vacía.";
    public static final String DEPARTMENT_REQUIRED = "El departamento no puede estar vacía.";
    public static final String CITY_DESCRIPTION_REQUIRED = "La descripción de la ciudad es obligatoria.";
    public static final String DEPARTMENT_DESCRIPTION_REQUIRED = "La descripción del departamento es obligatoria.";

    public static final String CITY_NAME_TOO_LONG = "La ciudad no puede tener más de " + MAX_CITY_NAME_LENGTH + " caracteres.";
    public static final String DEPARTMENT_NAME_TOO_LONG = "El departamento no puede tener más de " + MAX_DEPARTMENT_NAME_LENGTH + " caracteres.";
    public static final String CITY_DESCRIPTION_TOO_LONG = "La descripción de la ciudad no puede tener más de " + MAX_CITY_DESCRIPTION_LENGTH + " caracteres.";
    public static final String DEPARTMENT_DESCRIPTION_TOO_LONG = "La descripción del departamento no puede tener más de " + MAX_DEPARTMENT_DESCRIPTION_LENGTH + " caracteres.";

    public static final String DEPARTMENT_ALREADY_EXISTS = "El departamento ya está registrado.";
}
