package com.pragma.microserviceHouse.adapters.driven.jpa.mysql.entity;


import jakarta.persistence.*;
import lombok.*;

@Entity
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Builder
public class LocationEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(length = 50, nullable = false)
    private String city;

    @Column(length = 120, nullable = false)
    private String cityDescription;

    @Column(length = 50, nullable = false, unique = true)
    private String department;

    @Column(length = 120, nullable = false)
    private String departmentDescription;

}
