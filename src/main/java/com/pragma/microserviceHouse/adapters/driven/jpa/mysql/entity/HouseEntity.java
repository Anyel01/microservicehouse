package com.pragma.microserviceHouse.adapters.driven.jpa.mysql.entity;

import com.pragma.microserviceHouse.domain.model.HouseStatus;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;

@Entity
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Builder
public class HouseEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
    private String description;
    private int rooms;
    private int bathrooms;
    private Long price;
    private LocalDate publicationDate;

    @Enumerated(EnumType.STRING)
    private HouseStatus status;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "location_id")
    private LocationEntity location;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "category_id")
    private CategoryEntity category;

}
