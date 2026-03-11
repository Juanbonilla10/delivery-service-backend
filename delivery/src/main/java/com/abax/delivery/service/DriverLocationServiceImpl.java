package com.abax.delivery.service;


import com.abax.delivery.dto.request.DriverLocationRequest;
import com.abax.delivery.dto.response.DriverLocationResponse;
import com.abax.delivery.entity.Delivery;
import com.abax.delivery.entity.DriverLocation;
import com.abax.delivery.mapper.DriverLocationMapper;
import com.abax.delivery.repository.DeliveryRepository;
import com.abax.delivery.repository.DriverLocationRepository;
import com.abax.delivery.websocket.DeliveryEventPublisher;
import lombok.AllArgsConstructor;

import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

@Service
@AllArgsConstructor
public class DriverLocationServiceImpl implements DriverLocationService {

    private final DriverLocationRepository repository;
    private final DeliveryRepository deliveryRepository;
    private final DeliveryEventPublisher deliveryEventPublisher;

    @Override
    public void saveLocation(DriverLocationRequest request) {

        DriverLocation location = new DriverLocation();


        location.setId(UUID.randomUUID().toString());
        location.setDriverId(request.getDriverId());
        location.setLatitude(request.getLatitude());
        location.setLongitude(request.getLongitude());
        location.setCreatedAt(LocalDateTime.now());

        repository.save(location);

        List<Delivery> deliveries = deliveryRepository
                .findActiveDeliveryByDriver(request.getDriverId());

        if (deliveries.isEmpty()) {
            return;
        }


        for(Delivery delivery : deliveries){

           DriverLocationResponse driverLocationResponse =  DriverLocationMapper.toResponse(delivery,location);

            deliveryEventPublisher.publishDriverLocation(driverLocationResponse);

        }

    }
}
