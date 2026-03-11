package com.abax.delivery.controller;

import com.abax.delivery.dto.request.DriverLocationRequest;
import com.abax.delivery.dto.response.DriverLocationResponse;
import com.abax.delivery.service.DriverLocationService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/drivers")
public class DriverController {

    private final DriverLocationService locationService;

    public DriverController(DriverLocationService locationService) {
        this.locationService = locationService;
    }

    @PostMapping("/location")
    public ResponseEntity<Void> updateLocation(
            @RequestBody DriverLocationRequest request){

        locationService.saveLocation(request);

        return ResponseEntity.ok().build();
    }
}
