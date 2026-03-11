package com.abax.delivery.websocket.events;

import java.math.BigDecimal;

public class DeliveryAvailableEvent {

    private String deliveryId;
    private String orderId;
    private String customerName;
    private String address;
    private BigDecimal latitude;
    private BigDecimal longitude;
    private BigDecimal total;

    public DeliveryAvailableEvent(
            String deliveryId,
            String orderId,
            String customerName,
            String address,
            BigDecimal latitude,
            BigDecimal longitude,
            BigDecimal total) {

        this.deliveryId = deliveryId;
        this.orderId = orderId;
        this.customerName = customerName;
        this.address = address;
        this.latitude = latitude;
        this.longitude = longitude;
        this.total = total;
    }

    public String getDeliveryId() { return deliveryId; }
    public String getOrderId() { return orderId; }
    public String getCustomerName() { return customerName; }
    public String getAddress() { return address; }
    public BigDecimal getLatitude() { return latitude; }
    public BigDecimal getLongitude() { return longitude; }
    public BigDecimal getTotal() { return total; }
}
