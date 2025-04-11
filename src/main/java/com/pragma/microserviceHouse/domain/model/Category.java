package com.pragma.microserviceHouse.domain.model;

import java.util.List;

public class Category {

    private String id;
    private String name;
    private String description;


    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    // Constructor sin parámetros
    public Category() {
    }

    // Constructor con parámetros
    public Category(String id, String name, String description) {
        this.id = id;
        this.name = name;
        this.description = description;
    }

    // Constructor con parámetros adicionales
    public Category(String id, String name, String description, List<Object> objects) {
        this.id = id;
        this.name = name;
        this.description = description;
    }
}
