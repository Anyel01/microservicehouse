package com.pragma.microserviceHouse.domain.model;

public class Location {
    private Long id;
    private String city;
    private String cityDescription;
    private String department;
    private String departmentDescription;

    public Location(Long id, String city, String cityDescription, String department, String departmentDescription){
        this.id = id;
        this.city = city;
        this.cityDescription = cityDescription;
        this.department = department;
        this.departmentDescription = departmentDescription;
    }

    public Long getId() {
        return id;
    }

    public String getCity() {
        return city;
    }

    public String getCityDescription() {
        return cityDescription;
    }

    public String getDepartment() {
        return department;
    }

    public String getDepartmentDescription() {
        return departmentDescription;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public void setCity(String city) {
        this.city = city;
    }

    public void setCityDescription(String cityDescription) {
        this.cityDescription = cityDescription;
    }

    public void setDepartment(String department) {
        this.department = department;
    }

    public void setDepartmentDescription(String departmentDescription) {
        this.departmentDescription = departmentDescription;
    }
}
