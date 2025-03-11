package com.pragma.microserviceHouse.adapters.driving.http.dto.request;

import lombok.Getter;
import lombok.Setter;

@Setter
@Getter
public class AddLocationRequest {
    private String city;
    private String department;
    private String cityDescription;
    private String departmentDescription;
}
