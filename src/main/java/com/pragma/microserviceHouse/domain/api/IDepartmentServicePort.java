package com.pragma.microserviceHouse.domain.api;


import com.pragma.microserviceHouse.domain.model.Department;

import java.util.List;

public interface IDepartmentServicePort {
    void saveDepartment(Department department);
    List<Department> searchDepartments(String query, int page, int size, String sortBy, boolean ascending);
    long countAll();
}
