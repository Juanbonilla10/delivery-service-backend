package com.abax.delivery.mapper;

import com.abax.delivery.dto.response.DriverLocationResponse;
import com.abax.delivery.entity.Delivery;
import com.abax.delivery.entity.DriverLocation;

public class DriverLocationMapper {

    public static DriverLocationResponse toResponse(
            Delivery delivery,
            DriverLocation location
    ) {

        return new DriverLocationResponse(
                location.getId(),
                delivery.getId(),
                location.getLatitude(),
                location.getLongitude(),
                location.getCreatedAt()
        );

    }
}
