package com.pragma.microserviceHouse.adapters.driving.http.mapper;


import com.pragma.microserviceHouse.adapters.driving.http.dto.response.LocationResponse;
import com.pragma.microserviceHouse.domain.model.Location;
import org.mapstruct.Mapper;

import java.util.List;

@Mapper(componentModel = "spring")
public interface ILocationResponseMapper {
    LocationResponse toResponse(Location location);
    List<LocationResponse> toResponseList(List<Location> locations);
}