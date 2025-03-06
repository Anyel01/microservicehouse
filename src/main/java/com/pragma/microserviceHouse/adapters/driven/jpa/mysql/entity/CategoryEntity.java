package com.pragma.microserviceHouse.adapters.driven.jpa.mysql.entity;

import jakarta.persistence.Entity;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter

public class CategoryEntity {

    private Long id;
    private String name;
    private String description;



}
