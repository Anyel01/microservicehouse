package com.pragma.microserviceHouse.adapters.driving.http.dto.response;


import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class LocationResponse {
    private Long id;
    private String neighborhood;
    private String cityName;
    private String departmentName;
    private String cityDescription;
    private String departmentDescription;
}
