package com.abax.delivery.dto.request;

import lombok.Data;

import java.math.BigDecimal;
import java.util.List;

@Data
public class OrderRequestDTO {

    private String externalOrderId;
    private String customerName;
    private String phone;
    private String address;
    private BigDecimal latitude;
    private BigDecimal longitude;
    private BigDecimal total;
    private String notes;

    private List<OrderItemRequestDTO> items;

}
