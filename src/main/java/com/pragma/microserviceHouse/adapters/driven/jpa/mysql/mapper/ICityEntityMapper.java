package com.pragma.microserviceHouse.adapters.driven.jpa.mysql.mapper;

import com.pragma.microserviceHouse.adapters.driven.jpa.mysql.entity.CityEntity;
import com.pragma.microserviceHouse.domain.model.City;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface ICityEntityMapper {
    CityEntity toEntity(City city);
    City toModel(CityEntity entity);
}

