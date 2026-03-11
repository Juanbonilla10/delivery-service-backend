package com.abax.delivery.service;

import com.abax.delivery.dto.request.DriverLocationRequest;
import com.abax.delivery.dto.response.DriverLocationResponse;

public interface DriverLocationService {

    void saveLocation(DriverLocationRequest request);

}
