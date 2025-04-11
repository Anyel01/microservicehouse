package com.pragma.microserviceHouse.adapters.driven.jpa.mysql.mapper;

import com.pragma.microserviceHouse.adapters.driven.jpa.mysql.entity.DepartmentEntity;
import com.pragma.microserviceHouse.domain.model.Department;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface IDepartmentEntityMapper {
    DepartmentEntity toEntity(Department department);
    Department toModel(DepartmentEntity entity);
}