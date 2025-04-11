package com.pragma.microserviceHouse.adapters.driving.http.mapper;

import com.pragma.microserviceHouse.adapters.driving.http.dto.response.HouseResponse;
import com.pragma.microserviceHouse.domain.model.House;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface IHouseResponseMapper {
    @Mapping(target = "categoryId", source = "category.id")
    @Mapping(target = "locationId", source = "location.id")
    HouseResponse toResponse(House house);
}