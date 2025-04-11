package com.pragma.microserviceHouse.adapters.driving.http.controller;

import com.pragma.microserviceHouse.adapters.driving.http.dto.request.AddCategoryRequest;
import com.pragma.microserviceHouse.adapters.driving.http.dto.response.CategoryResponse;
import com.pragma.microserviceHouse.adapters.driving.http.mapper.ICategoryRequestMapper;
import com.pragma.microserviceHouse.adapters.driving.http.mapper.ICategoryResponseMapper;
import com.pragma.microserviceHouse.domain.api.ICategoryServicePort;
import com.pragma.microserviceHouse.domain.model.Category;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/category")
@RequiredArgsConstructor
public class CategoryRestControllerAdapter {

    private final ICategoryServicePort categoryServicePort;
    private final ICategoryRequestMapper categoryRequestMapper;
    private final ICategoryResponseMapper categoryResponseMapper;

    @PostMapping("/")
    public ResponseEntity<Void> addCategory(@RequestBody AddCategoryRequest request) {
        categoryServicePort.saveCategory(categoryRequestMapper.addRequestToCategory(request));
        return ResponseEntity.status(HttpStatus.CREATED).build();
    }

    @GetMapping("/searchAll")
    public ResponseEntity<List<CategoryResponse>> getAllCategories(
            @RequestParam(value = "page", defaultValue = "0") int page,
            @RequestParam(value = "size", defaultValue = "10") int size,
            @RequestParam(value = "asc", defaultValue = "true") boolean asc,
            @RequestParam(value = "name", required = false) String name) {
        List<Category> categories = categoryServicePort.getCategories(page, size, asc, name);
        List<CategoryResponse> responseList = categoryResponseMapper.toCategoryResponseList(categories);
        return ResponseEntity.ok(responseList);
    }


}
