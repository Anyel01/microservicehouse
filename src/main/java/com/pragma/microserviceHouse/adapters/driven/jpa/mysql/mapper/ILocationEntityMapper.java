package com.pragma.microserviceHouse.adapters.driven.jpa.mysql.mapper;

import com.pragma.microserviceHouse.adapters.driven.jpa.mysql.entity.LocationEntity;
import com.pragma.microserviceHouse.domain.model.Location;

public interface ILocationEntityMapper {

    LocationEntity toEntity(Location location);

    Location toModel(LocationEntity locationEntity);


}
