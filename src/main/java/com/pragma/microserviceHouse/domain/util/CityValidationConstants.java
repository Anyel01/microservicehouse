package com.pragma.microserviceHouse.domain.util;

public class CityValidationConstants {
    private CityValidationConstants() {}

    // --- Longitudes máximas ---
    public static final int MAX_CITY_NAME_LENGTH = 50;
    public static final int MAX_CITY_DESCRIPTION_LENGTH = 120;

    // --- Mensajes de error ---
    public static final String CITY_REQUIRED = "La ciudad no puede estar vacía.";
    public static final String CITY_DESCRIPTION_REQUIRED = "La descripción de la ciudad es obligatoria.";

    public static final String CITY_NAME_TOO_LONG = "La ciudad no puede tener más de " + MAX_CITY_NAME_LENGTH + " caracteres.";
    public static final String CITY_DESCRIPTION_TOO_LONG = "La descripción de la ciudad no puede tener más de " + MAX_CITY_DESCRIPTION_LENGTH + " caracteres.";

}
