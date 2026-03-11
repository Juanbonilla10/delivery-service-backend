package com.abax.delivery.mapper;

import com.abax.delivery.dto.response.DeliveryResponseDTO;
import com.abax.delivery.entity.Delivery;

public class DeliveryMapper {

    public static DeliveryResponseDTO toDTO(Delivery delivery) {

        DeliveryResponseDTO dto = new DeliveryResponseDTO();

        dto.setId(delivery.getId());
        dto.setOrderId(delivery.getOrderId());
        dto.setDriverId(delivery.getDriverId());
        dto.setStatus(delivery.getStatus());
        dto.setAssignedAt(delivery.getAssignedAt());

        return dto;
    }
}
