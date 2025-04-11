package com.pragma.microserviceHouse.adapters.driving.http.dto.response;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class HouseResponse {
    private Long id;
    private String name;
    private String description;
    private int rooms;
    private int bathrooms;
    private Long price;
    private LocalDate publicationDate;
    private String status;
    private Long categoryId;
    private Long locationId;
}
