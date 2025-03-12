package com.pragma.microserviceHouse.adapters.driven.jpa.mysql.mapper;

import com.pragma.microserviceHouse.domain.model.Location;
import com.pragma.microserviceHouse.adapters.driven.jpa.mysql.entity.LocationEntity;
import org.mapstruct.Mapper;

import java.util.List;

@Mapper(componentModel = "spring")
public interface ILocationEntityMapper {

    LocationEntity toEntity(Location location);

    Location toModel(LocationEntity locationEntity);

    List<Location> toModelList(List<LocationEntity> entityList);

    List<LocationEntity> toEntityList(List<Location> modelList);


}
