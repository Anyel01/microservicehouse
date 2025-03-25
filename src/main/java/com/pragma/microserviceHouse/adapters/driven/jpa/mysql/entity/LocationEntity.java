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
    private String city;
    private String cityDescription;
    private String department;
    private String departmentDescription;

}
