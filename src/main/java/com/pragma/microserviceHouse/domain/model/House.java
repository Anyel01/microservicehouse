package com.pragma.microserviceHouse.domain.model;

import java.math.BigDecimal;
import java.time.LocalDate;

public class House {
    private Long id;
    private String name;
    private String description;
    private Category category;
    private int rooms;
    private int bathrooms;
    private BigDecimal price;
    private Location location;
    private LocalDate publicationDate;
    private HouseStatus status;

    public House(Long id, String name, String description, Category category, int rooms, int bathrooms, BigDecimal price, Location location, LocalDate publicationDate, HouseStatus status) {
        this.id = id;
        this.name = name;
        this.description = description;
        this.category = category;
        this.rooms = rooms;
        this.bathrooms = bathrooms;
        this.price = price;
        this.location = location;
        this.publicationDate = publicationDate;
        this.status = status;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public Category getCategory() {
        return category;
    }

    public void setCategory(Category category) {
        this.category = category;
    }

    public int getRooms() {
        return rooms;
    }

    public void setRooms(int rooms) {
        this.rooms = rooms;
    }

    public int getBathrooms() {
        return bathrooms;
    }

    public void setBathrooms(int bathrooms) {
        this.bathrooms = bathrooms;
    }

    public BigDecimal getPrice() {
        return price;
    }

    public void setPrice(BigDecimal price) {
        this.price = price;
    }

    public Location getLocation() {
        return location;
    }

    public void setLocation(Location location) {
        this.location = location;
    }

    public LocalDate getPublicationDate() {
        return publicationDate;
    }

    public void setPublicationDate(LocalDate publicationDate) {
        this.publicationDate = publicationDate;
    }

    public HouseStatus getStatus() {
        return status;
    }

    public void setStatus(HouseStatus status) {
        this.status = status;
    }
}

