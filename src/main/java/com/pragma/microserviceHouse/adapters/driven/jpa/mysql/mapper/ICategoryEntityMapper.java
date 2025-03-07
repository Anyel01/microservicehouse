package com.pragma.microserviceHouse.adapters.driven.jpa.mysql.mapper;

import com.pragma.microserviceHouse.adapters.driven.jpa.mysql.entity.CategoryEntity;
import com.pragma.microserviceHouse.domain.model.Category;
import org.mapstruct.IterableMapping;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.util.List;

@Mapper(componentModel = "spring")
public interface ICategoryEntityMapper {

    @Mapping(source = "id", target = "id")
    @Mapping(source = "name", target = "name")
    @Mapping(source = "description", target = "description")
    Category toModel(CategoryEntity categoryEntity);

    @Mapping(source = "id", target = "id")
    @Mapping(source = "name", target = "name")
    @Mapping(source = "description", target = "description")
    CategoryEntity toEntity(Category category);

    @IterableMapping(elementTargetType = Category.class)
    List<Category> toModelList(List<CategoryEntity> categoryEntities);

    @IterableMapping(elementTargetType = CategoryEntity.class)
    List<CategoryEntity> toEntityList(List<Category> categories);
}
