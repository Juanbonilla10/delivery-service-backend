package com.abax.delivery.mapper;

import com.abax.delivery.dto.request.OrderItemRequestDTO;
import com.abax.delivery.dto.request.OrderRequestDTO;
import com.abax.delivery.entity.Order;
import com.abax.delivery.entity.OrderItem;

import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

public class OrderMapper {

    public static Order toEntity(OrderRequestDTO dto){

        Order order = new Order();

        order.setId(UUID.randomUUID().toString());
        order.setExternalOrderId(dto.getExternalOrderId());
        order.setCustomerName(dto.getCustomerName());
        order.setPhone(dto.getPhone());
        order.setAddress(dto.getAddress());
        order.setLatitude(dto.getLatitude());
        order.setLongitude(dto.getLongitude());
        order.setTotal(dto.getTotal());
        order.setNotes(dto.getNotes());

        return order;
    }

    public static List<OrderItem> toItems(List<OrderItemRequestDTO> items, String orderId){

        return items.stream().map(i -> {

            Order order = new Order();
            order.setId(orderId);

            OrderItem item = new OrderItem();

            item.setId(UUID.randomUUID().toString());
            item.setOrder(order);
            item.setProductId(i.getProductId());
            item.setProductName(i.getProductName());
            item.setQuantity(i.getQuantity());
            item.setPrice(i.getPrice());
            item.setSubtotal(i.getSubtotal());
            item.setNotes(i.getNotes());

            return item;

        }).collect(Collectors.toList());
    }

}
