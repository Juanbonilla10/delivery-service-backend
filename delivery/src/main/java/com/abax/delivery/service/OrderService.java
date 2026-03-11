package com.abax.delivery.service;

import com.abax.delivery.dto.request.OrderRequestDTO;
import com.abax.delivery.dto.response.OrderResponseDTO;

public interface OrderService {

    OrderResponseDTO createOrder(OrderRequestDTO request);
}
