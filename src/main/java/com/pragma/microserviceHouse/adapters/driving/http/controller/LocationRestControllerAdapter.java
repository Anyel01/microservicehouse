package com.pragma.microserviceHouse.adapters.driving.http.controller;

import com.pragma.microserviceHouse.adapters.driving.http.dto.request.AddLocationRequest;
import com.pragma.microserviceHouse.adapters.driving.http.mapper.ILocationRequestMapper;
import com.pragma.microserviceHouse.domain.api.ILocationServicePort;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/locations")
@RequiredArgsConstructor
public class LocationRestControllerAdapter {

    private final ILocationServicePort locationServicePort;
    private final ILocationRequestMapper locationRequestMapper;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public void createLocation(@RequestBody AddLocationRequest request) {
        locationServicePort.saveLocation(locationRequestMapper.toModel(request));
    }
}
