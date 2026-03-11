package com.abax.delivery.dto.response;

import com.abax.delivery.entity.DeliveryStatus;

import java.time.LocalDateTime;

public class AvailableDeliveryResponse {
    private String deliveryId;
    private String orderId;
    private DeliveryStatus status;
    private LocalDateTime createdAt;

    public AvailableDeliveryResponse(
            String deliveryId,
            String orderId,
            DeliveryStatus status,
            LocalDateTime createdAt) {
        this.deliveryId = deliveryId;
        this.orderId = orderId;
        this.status = status;
        this.createdAt = createdAt;
    }

    public String getDeliveryId() {
        return deliveryId;
    }

    public String getOrderId() {
        return orderId;
    }

    public DeliveryStatus getStatus() {
        return status;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }
}
