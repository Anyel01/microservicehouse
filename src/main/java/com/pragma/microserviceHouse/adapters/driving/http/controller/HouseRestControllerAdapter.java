package com.pragma.microserviceHouse.adapters.driving.http.controller;
import com.pragma.microserviceHouse.adapters.driving.http.dto.request.PublishHouseRequest;
import com.pragma.microserviceHouse.adapters.driving.http.dto.response.HouseResponse;
import com.pragma.microserviceHouse.adapters.driving.http.mapper.IHouseRequestMapper;
import com.pragma.microserviceHouse.adapters.driving.http.mapper.IHouseResponseMapper;
import com.pragma.microserviceHouse.domain.api.IHouseServicePort;
import jakarta.validation.constraints.Size;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
@Validated
@RestController
@RequestMapping("/house")
@RequiredArgsConstructor
public class HouseRestControllerAdapter {

    private final IHouseServicePort houseServicePort;
    private final IHouseRequestMapper houseRequestMapper;
    private final IHouseResponseMapper houseResponseMapper;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public void publishHouse(@RequestBody PublishHouseRequest request) {
        houseServicePort.publishHouse(houseRequestMapper.toModel(request));
    }

    @GetMapping("/search")
    public Page<HouseResponse> searchHouses(
            @RequestParam(required = false, defaultValue = "") @Size(max = 355) String query,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(defaultValue = "publicationDate") String sortBy,
            @RequestParam(defaultValue = "true") boolean ascending
    ) {
        Pageable pageable = createPageable(page, size, sortBy, ascending);

        List<HouseResponse> responses = houseServicePort.searchHouses(query, pageable).stream()
                .map(houseResponseMapper::toResponse)
                .toList();

        long total = houseServicePort.countSearchResults(query); // Este método lo agregas a tu service port si quieres soporte para paginado correcto

        return new PageImpl<>(responses, pageable, total);
    }

    private Pageable createPageable(int page, int size, String sortBy, boolean ascending) {
        Sort sort = ascending ? Sort.by(sortBy).ascending() : Sort.by(sortBy).descending();
        return PageRequest.of(page, size, sort);
    }

}
