package com.pragma.microserviceHouse.adapters.driving.http.mapper;

import com.pragma.microserviceHouse.adapters.driving.http.dto.response.CategoryResponse;
import com.pragma.microserviceHouse.domain.model.Category;

import java.util.List;

public interface ICategoryResponseMapper {

    CategoryResponse toCategoryResponse(Category category);

    List<CategoryResponse> toCategoryResponseList(List<Category> category);
}
