package com.pragma.microserviceHouse.domain.api;

import com.pragma.microserviceHouse.domain.model.Category;
import org.springframework.data.domain.Page;

import java.util.List;

public interface ICategoryServicePort {
    void saveCategory(Category category);

    Category getCategory(String name);

    List<Category> getCategories(Integer page, Integer size, boolean asc, String name);
    Long countAllCategories();

    List<Category> getAllCategories(Integer page, Integer size);
}
