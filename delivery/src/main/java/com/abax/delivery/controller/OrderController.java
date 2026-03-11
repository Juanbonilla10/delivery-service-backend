package com.abax.delivery.controller;

import com.abax.delivery.dto.request.OrderRequestDTO;
import com.abax.delivery.dto.response.OrderResponseDTO;
import com.abax.delivery.service.OrderService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/orders")
@RequiredArgsConstructor
public class OrderController {

    private final OrderService orderService;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public OrderResponseDTO createOrder(
            @RequestBody OrderRequestDTO request){

        return orderService.createOrder(request);
    }
}
