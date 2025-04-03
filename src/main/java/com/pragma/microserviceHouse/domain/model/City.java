package com.pragma.microserviceHouse.domain.model;

public class City {
    private Long id;
    private String city;
    private String cityDescription;

    public City(Long id, String city, String cityDescription){
        this.id = id;
        this.city = city;
        this.cityDescription = cityDescription;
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


    public void setId(Long id) {
        this.id = id;
    }

    public void setCity(String city) {
        this.city = city;
    }

    public void setCityDescription(String cityDescription) {
        this.cityDescription = cityDescription;
    }


}
