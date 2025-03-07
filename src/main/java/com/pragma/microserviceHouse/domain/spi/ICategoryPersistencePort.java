package com.pragma.microserviceHouse.domain.spi;

import com.pragma.microserviceHouse.domain.model.Category;
import org.springframework.data.domain.Pageable;

import java.util.List;

public interface ICategoryPersistencePort {
    boolean existsById(Long id);

    void saveCategory(Category category);
    Category getCategory(String name);

    List<Category> getAllCategorys(Integer page, Integer size);

    List<Category> getCategorys(Pageable pageable);

    List<Category> getCategorys(Integer page, Integer size, boolean asc);
}
