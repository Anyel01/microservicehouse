package com.pragma.microserviceHouse.adapters.driving.http.controller;

import com.pragma.microserviceHouse.adapters.driving.http.dto.request.AddLocationRequest;
import com.pragma.microserviceHouse.adapters.driving.http.dto.response.LocationResponse;
import com.pragma.microserviceHouse.adapters.driving.http.mapper.ILocationRequestMapper;
import com.pragma.microserviceHouse.adapters.driving.http.mapper.ILocationResponseMapper;
import com.pragma.microserviceHouse.domain.api.ILocationServicePort;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import org.springframework.data.domain.Pageable;
import java.util.List;

@RestController
@RequestMapping("/locations")
@RequiredArgsConstructor
public class LocationRestControllerAdapter {

    private final ILocationServicePort locationServicePort;
    private final ILocationRequestMapper locationRequestMapper;
    private final ILocationResponseMapper locationResponseMapper;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public void createLocation(@RequestBody AddLocationRequest request) {
        locationServicePort.saveLocation(locationRequestMapper.toModel(request));
    }

    @GetMapping("/search")
    public Page<LocationResponse> searchLocations(
            @RequestParam String query,
            @RequestParam int page,
            @RequestParam int size,
            @RequestParam(defaultValue = "city") String sortBy,
            @RequestParam(defaultValue = "true") boolean ascending
    ) {
        Sort.Direction direction = ascending ? Sort.Direction.ASC : Sort.Direction.DESC;
        Pageable pageable = PageRequest.of(page, size, Sort.by(direction, sortBy));

        return locationServicePort
                .searchLocations(query, pageable, sortBy, ascending)
                .stream()
                .map(locationResponseMapper::toResponse)
                .toList();
    }

}