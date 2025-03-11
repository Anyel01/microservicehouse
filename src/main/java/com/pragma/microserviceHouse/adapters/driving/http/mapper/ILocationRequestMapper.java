package com.pragma.microserviceHouse.adapters.driving.http.mapper;

import com.pragma.microserviceHouse.adapters.driving.http.dto.request.AddLocationRequest;
import com.pragma.microserviceHouse.domain.model.Location;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface ILocationRequestMapper {
    Location toModel(AddLocationRequest addLocationRequest);
}
