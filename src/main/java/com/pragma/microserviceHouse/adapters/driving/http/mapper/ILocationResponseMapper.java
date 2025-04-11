package com.pragma.microserviceHouse.adapters.driving.http.mapper;

import com.pragma.microserviceHouse.adapters.driving.http.dto.response.LocationResponse;
import com.pragma.microserviceHouse.domain.model.Location;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.util.List;

@Mapper(componentModel = "spring")
public interface ILocationResponseMapper {

    @Mapping(source = "id", target = "id")
    @Mapping(source = "neighborhood", target = "neighborhood")
    @Mapping(source = "city.name", target = "cityName")
    @Mapping(source = "city.description", target = "cityDescription")
    @Mapping(source = "city.department.name", target = "departmentName")
    @Mapping(source = "city.department.description", target = "departmentDescription")
    LocationResponse toResponse(Location location);

}