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

    // HU 4: Buscar ubicaciones
    @GetMapping("/search")
    public Page<LocationResponse> searchLocations(
            @RequestParam String text,
            @RequestParam int page,
            @RequestParam int size,
            @RequestParam(defaultValue = "city") String sortBy,
            @RequestParam(defaultValue = "true") boolean ascending
    ) {
        List<Location> locations = locationServicePort.searchLocations(text, page, size, sortBy, ascending);
        List<LocationResponse> mappedResponses = locations.stream()
                .map(locationResponseMapper::toResponse)
                .toList();

        long total = locationServicePort.countAll(); // puedes personalizar si deseas contar solo los que hacen match con el texto

        Pageable pageable = PageRequest.of(page, size, Sort.by(ascending ? Sort.Direction.ASC : Sort.Direction.DESC, sortBy));
        return new PageImpl<>(mappedResponses, pageable, total);
    }

}
