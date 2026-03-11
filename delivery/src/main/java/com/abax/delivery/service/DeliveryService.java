package com.abax.delivery.service;

import com.abax.delivery.dto.request.ClaimDeliveryRequestDTO;
import com.abax.delivery.dto.response.AvailableDeliveryResponse;
import com.abax.delivery.dto.response.DeliveryResponseDTO;

import java.util.List;

public interface DeliveryService {
    DeliveryResponseDTO claimDelivery(String deliveryId, ClaimDeliveryRequestDTO request);

    List<AvailableDeliveryResponse> getAvailableDeliveries();

    void pickupDelivery(String deliveryId);

    void completeDelivery(String deliveryId);

    void cancelDelivery(String deliveryId);
}
