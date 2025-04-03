package com.pragma.microserviceHouse.domain.util;

public class DepartmentValidationConstants {

    public static final int MAX_DEPARTMENT_NAME_LENGTH = 50;
    public static final int MAX_DEPARTMENT_DESCRIPTION_LENGTH = 120;

    // --- Mensajes de error ---
    public static final String DEPARTMENT_REQUIRED = "El departamento no puede estar vacía.";
    public static final String DEPARTMENT_DESCRIPTION_REQUIRED = "La descripción del departamento es obligatoria.";

    public static final String DEPARTMENT_NAME_TOO_LONG = "El departamento no puede tener más de " + MAX_DEPARTMENT_NAME_LENGTH + " caracteres.";
    public static final String DEPARTMENT_DESCRIPTION_TOO_LONG = "La descripción del departamento no puede tener más de " + MAX_DEPARTMENT_DESCRIPTION_LENGTH + " caracteres.";

    public static final String DEPARTMENT_ALREADY_EXISTS = "El departamento ya está registrado.";
}
