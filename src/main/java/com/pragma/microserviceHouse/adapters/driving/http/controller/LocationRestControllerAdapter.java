package com.pragma.microserviceHouse.adapters.driving.http.controller;

import com.pragma.microserviceHouse.adapters.driving.http.dto.request.AddLocationRequest;
import com.pragma.microserviceHouse.adapters.driving.http.dto.response.LocationResponse;
import com.pragma.microserviceHouse.adapters.driving.http.mapper.ILocationRequestMapper;
import com.pragma.microserviceHouse.adapters.driving.http.mapper.ILocationResponseMapper;
import com.pragma.microserviceHouse.domain.api.ILocationServicePort;
import com.pragma.microserviceHouse.domain.model.Location;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.*;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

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
        List<Location> locations = locationServicePort.searchLocations(query, page, size, sortBy, ascending);
        Pageable pageable = PageRequest.of(page, size, ascending ? Sort.by(sortBy).ascending() : Sort.by(sortBy).descending());
        List<LocationResponse> responses = locations.stream()
                .map(locationResponseMapper::toResponse)
                .toList();
        return new PageImpl<>(responses, pageable, locationServicePort.countAll());
    }

    private Pageable createPageable(int page, int size, String sortBy, boolean ascending) {
        Sort sort = ascending ? Sort.by(sortBy).ascending() : Sort.by(sortBy).descending();
        return PageRequest.of(page, size, sort);
    }
}