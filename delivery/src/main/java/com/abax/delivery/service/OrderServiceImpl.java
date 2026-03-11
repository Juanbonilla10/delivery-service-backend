package com.abax.delivery.service;


import com.abax.delivery.dto.request.OrderRequestDTO;
import com.abax.delivery.dto.response.OrderResponseDTO;
import com.abax.delivery.entity.Delivery;
import com.abax.delivery.entity.DeliveryStatus;
import com.abax.delivery.entity.Order;
import com.abax.delivery.entity.OrderItem;
import com.abax.delivery.mapper.OrderMapper;
import com.abax.delivery.repository.DeliveryRepository;
import com.abax.delivery.repository.OrderItemRepository;
import com.abax.delivery.repository.OrderRepository;
import com.abax.delivery.websocket.DeliveryEventPublisher;
import com.abax.delivery.websocket.events.DeliveryAvailableEvent;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class OrderServiceImpl implements OrderService{

    private final OrderRepository orderRepository;
    private final OrderItemRepository orderItemRepository;

    private final DeliveryRepository deliveryRepository;

    private final DeliveryEventPublisher deliveryEventPublisher;

    @Override
    public OrderResponseDTO createOrder(OrderRequestDTO request) {

        Order order = OrderMapper.toEntity(request);

        orderRepository.save(order);

        List<OrderItem> items =
                OrderMapper.toItems(request.getItems(), order.getId());

        orderItemRepository.saveAll(items);

        // Crear delivery disponible
        Delivery delivery = new Delivery();

        delivery.setId(UUID.randomUUID().toString());
        delivery.setOrderId(order.getId());
        delivery.setStatus(DeliveryStatus.AVAILABLE);
        delivery.setCreatedAt(LocalDateTime.now());

        deliveryRepository.save(delivery);

        DeliveryAvailableEvent event = new DeliveryAvailableEvent(
                delivery.getId(),
                order.getId(),
                order.getCustomerName(),
                order.getAddress(),
                order.getLatitude(),
                order.getLongitude(),
                order.getTotal()
        );

        deliveryEventPublisher.publishDeliveryAvailable(event);

        return OrderResponseDTO.builder()
                .orderId(order.getId())
                .message("Order created successfully")
                .build();
    }
}
