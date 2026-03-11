package com.abax.delivery.dto.response;

import com.abax.delivery.entity.DeliveryStatus;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;


@Data
@NoArgsConstructor  // <--- ESTO ES LO QUE FALTA
@AllArgsConstructor
public class DeliveryResponseDTO {

    private String deliveryId;
    private String orderId;
    private String driverId;
    private DeliveryStatus status;
    private LocalDateTime assignedAt;

    public String getId() {
        return deliveryId;
    }

    public void setId(String id) {
        this.deliveryId = id;
    }

    public String getOrderId() {
        return orderId;
    }

    public void setOrderId(String orderId) {
        this.orderId = orderId;
    }

    public String getDriverId() {
        return driverId;
    }

    public void setDriverId(String driverId) {
        this.driverId = driverId;
    }

    public DeliveryStatus getStatus() {
        return status;
    }

    public void setStatus(DeliveryStatus status) {
        this.status = status;
    }

    public LocalDateTime getAssignedAt() {
        return assignedAt;
    }

    public void setAssignedAt(LocalDateTime assignedAt) {
        this.assignedAt = assignedAt;
    }
}
