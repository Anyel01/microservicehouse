package com.pragma.microserviceHouse.adapters.driving.http.dto.request;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class SearchLocationRequest {
    private String text;
    private String sortBy;
    private boolean ascending;
    private int page;
    private int size;
}
