package com.pragma.microserviceHouse.domain.model;

public class Department {
    private Long id;
    private String department;
    private String departmentDescription;

    public Department(Long id, String department, String departmentDescription){
        this.id = id;
        this.department = department;
        this.departmentDescription = departmentDescription;
    }

    public Long getId() {
        return id;
    }

    public String getDepartment() {
        return department;
    }

    public String getDepartmentDescription() {
        return departmentDescription;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public void setDepartment(String department) {
        this.department = department;
    }

    public void setDepartmentDescription(String departmentDescription) {
        this.departmentDescription = departmentDescription;
    }
}
