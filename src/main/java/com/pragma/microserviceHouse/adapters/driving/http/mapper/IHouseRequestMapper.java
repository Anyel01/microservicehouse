package com.pragma.microserviceHouse.adapters.driving.http.mapper;

import com.pragma.microserviceHouse.adapters.driving.http.dto.request.PublishHouseRequest;
import com.pragma.microserviceHouse.domain.model.Category;
import com.pragma.microserviceHouse.domain.model.House;
import com.pragma.microserviceHouse.domain.model.Location;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Named;

@Mapper(componentModel = "spring")
public interface IHouseRequestMapper {
    @Mapping(target = "category.id", source = "categoryId")
    @Mapping(target = "location.id", source = "locationId")
    @Mapping(target = "status", source = "status")
    @Mapping(target = "publicationDate", source = "publicationDate")
    @Mapping(target = "bathrooms", source = "bathrooms")
    @Mapping(target = "price", source = "price")
    @Mapping(target = "name", source = "name")
    @Mapping(target = "description", source = "description")
    @Mapping(target = "rooms", source = "rooms")
    @Mapping(target = "id", ignore = true)
    House toModel(PublishHouseRequest request);

    @Named("mapCategoryFromId")
    default Category mapCategoryFromId(String id) {
        return new Category(id, null, null, null);
    }

    @Named("mapLocationFromId")
    default Location mapLocationFromId(Long id) {
        return new Location(id, null, null, null);
    }
}

