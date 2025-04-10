package com.pragma.microserviceHouse.domain.model;

public class Location {
    private Long id;
    private String neighborhood;
    private Department department;
    private City city;

    public Location(Long id, String neighborhood, Department department,City city) {
        this.id = id;
        this.neighborhood = neighborhood;
        this.department = department;
        this.city = city;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNeighborhood() {
        return neighborhood;
    }

    public void setNeighborhood(String neighborhood) {
        this.neighborhood = neighborhood;
    }

    public City getCity() {
        return city;
    }

    public void setCity(City city) {
        this.city = city;
    }

    public Department getDepartment() {
        return department;
    }

    public void setDepartment(Department department) {
        this.department = department;
    }
}
