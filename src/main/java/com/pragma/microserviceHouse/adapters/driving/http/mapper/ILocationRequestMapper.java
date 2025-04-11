package com.pragma.microserviceHouse.adapters.driving.http.mapper;

import com.pragma.microserviceHouse.adapters.driving.http.dto.request.AddLocationRequest;
import com.pragma.microserviceHouse.domain.model.City;
import com.pragma.microserviceHouse.domain.model.Department;
import com.pragma.microserviceHouse.domain.model.Location;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Named;

@Mapper(componentModel = "spring")
public interface ILocationRequestMapper {

    @Mapping(target = "city", source = "cityId", qualifiedByName = "mapCityFromId")
    @Mapping(target = "department", source = "departmentId", qualifiedByName = "mapDepartmentFromId")
    @Mapping(target = "neighborhood", source = "neighborhood")
    Location toModel(AddLocationRequest request);

    @Named("mapCityFromId")
    default City mapCityFromId(Long id) {
        // Al crear la ubicación solo necesitas el ID de la ciudad
        return new City(id, null, null, null);
    }

    @Named("mapDepartmentFromId")
    default Department mapDepartmentFromId(Long id) {
        return new Department(id, null, null);
    }

}
