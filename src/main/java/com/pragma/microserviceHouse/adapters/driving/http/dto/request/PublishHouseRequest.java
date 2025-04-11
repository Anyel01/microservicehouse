package com.pragma.microserviceHouse.adapters.driving.http.dto.request;

import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;

@Setter
@Getter
public class PublishHouseRequest {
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
