package com.pragma.microserviceHouse.adapters.driving.http.controller;

import com.pragma.microserviceHouse.adapters.driving.http.dto.request.AddCategoryRequest;
import com.pragma.microserviceHouse.adapters.driving.http.dto.response.CategoryResponse;
import com.pragma.microserviceHouse.adapters.driving.http.mapper.ICategoryRequestMapper;
import com.pragma.microserviceHouse.adapters.driving.http.mapper.ICategoryResponseMapper;
import com.pragma.microserviceHouse.domain.api.ICategoryServicePort;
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


    @GetMapping("/search/{categoryName}")
    public ResponseEntity<CategoryResponse> getCategory(@PathVariable String categoryName) {
        CategoryResponse categoryResponse = categoryResponseMapper.toCategoryResponse(categoryServicePort.getCategory(categoryName));
        return ResponseEntity.ok(categoryResponse);
    }
    
    @GetMapping("/searchAll")
    public ResponseEntity<Page<CategoryResponse>> getAllCategories(
            @RequestParam(value = "page", defaultValue = "0") int page,
            @RequestParam(value = "size", defaultValue = "10") int size,
            @RequestParam(value = "asc", defaultValue = "true") boolean asc) {
        Page<CategoryResponse> categoryResponses = categoryResponseMapper
                .toCategoryResponseList(categoryServicePort.getCategories(page, size, asc));
        return ResponseEntity.ok(categoryResponses);
    }


}
