package com.pragma.microserviceHouse.adapters.driving.http.mapper;


import com.pragma.microserviceHouse.adapters.driving.http.dto.response.LocationResponse;
import com.pragma.microserviceHouse.domain.model.Location;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface ILocationResponseMapper {
    LocationResponse toResponse(Location location);
}
