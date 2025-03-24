package com.pragma.microserviceHouse.adapters.Handler;

import com.pragma.microserviceHouse.adapters.driving.http.dto.response.CategoryResponse;
import com.pragma.microserviceHouse.adapters.driving.http.dto.response.PageResponse;
import com.pragma.microserviceHouse.adapters.driving.http.mapper.ICategoryResponseMapper;
import com.pragma.microserviceHouse.domain.api.ICategoryServicePort;
import com.pragma.microserviceHouse.domain.model.Category;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.stream.Collectors;

@Component
public class ExceptionHandler {

    private final ICategoryServicePort categoryServicePort;
    private final ICategoryResponseMapper categoryResponseMapper;

    public ExceptionHandler(ICategoryServicePort categoryServicePort,
                            ICategoryResponseMapper categoryResponseMapper) {
        this.categoryServicePort = categoryServicePort;
        this.categoryResponseMapper = categoryResponseMapper;
    }

    public PageResponse<CategoryResponse> getCategories(int page, int size, boolean ascending) {
        List<Category> categories = categoryServicePort.getCategories(page, size, ascending, null);
        Long total = categoryServicePort.countAllCategories();

        List<CategoryResponse> responses = categories.stream()
                .map(categoryResponseMapper::toCategoryResponse)
                .collect(Collectors.toList());

        return new PageResponse<>(responses, page, size, total);
    }

    public void saveCategory(Category category) {
        categoryServicePort.saveCategory(category);
    }

    public Category getCategory(String name) {
        return categoryServicePort.getCategory(name);
    }
}
