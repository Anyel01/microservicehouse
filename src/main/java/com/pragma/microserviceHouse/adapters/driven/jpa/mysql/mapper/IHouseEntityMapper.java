package com.pragma.microserviceHouse.adapters.driven.jpa.mysql.mapper;

import com.pragma.microserviceHouse.adapters.driven.jpa.mysql.entity.HouseEntity;
import com.pragma.microserviceHouse.domain.model.House;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface IHouseEntityMapper {

    @Mapping(target = "category.id", source = "category.id")
    @Mapping(target = "location.id", source = "location.id")
    @Mapping(target = "name", source = "name")
    @Mapping(target = "description", source = "description")
    @Mapping(target = "rooms", source = "rooms")
    @Mapping(target = "publicationDate", source = "publicationDate")
    @Mapping(target = "status", source = "status")
    House toModel(HouseEntity entity);

    @Mapping(target = "category.id", source = "category.id")
    @Mapping(target = "location.id", source = "location.id")
    @Mapping(target = "name", source = "name")
    @Mapping(target = "description", source = "description")
    @Mapping(target = "rooms", source = "rooms")
    @Mapping(target = "publicationDate", source = "publicationDate")
    @Mapping(target = "status", source = "status")
    HouseEntity toEntity(House model);
}