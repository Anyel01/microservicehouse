package com.pragma.microserviceHouse.adapters.driving.http.mapper;

import com.pragma.microserviceHouse.adapters.driving.http.dto.request.AddCategoryRequest;
import com.pragma.microserviceHouse.adapters.driving.http.dto.request.UpdateCategoryRequest;
import com.pragma.microserviceHouse.domain.model.Category;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface ICategoryRequestMapper {

    @Mapping(target = "id", ignore = true)
    Category addRequestToCategory(AddCategoryRequest addCategoryRequest);

    Category updateRequestToCategory(UpdateCategoryRequest updateCategoryRequest);

}
