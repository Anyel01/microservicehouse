package com.pragma.microserviceHouse.domain.model;

public class Location {
    private Long id;
    private String neighborhood;

    public Location(Long id, String neighborhood){
        this.id = id;
        this.neighborhood = neighborhood;

    }

    public Long getId() {
        return id;
    }

    public String getNeighborhood() {
        return neighborhood;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public void setNeighborhood(String neighborhood) {
        this.neighborhood = neighborhood;
    }

}
