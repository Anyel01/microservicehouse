package com.pragma.microserviceHouse.domain.spi;

import com.pragma.microserviceHouse.domain.model.Department;

import java.util.List;

public interface IDepartmentPersistencePort {

    void saveDepartment(Department department);
    List<Department> searchDepartments(String query, int page, int size, String sortBy, boolean ascending);
    long countAllDepartments();
    boolean existsByDepartmentIgnoreCase(String department);
}
