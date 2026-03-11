package com.abax.delivery.service;

import com.abax.delivery.dto.request.ClaimDeliveryRequestDTO;
import com.abax.delivery.dto.response.AvailableDeliveryResponse;
import com.abax.delivery.dto.response.DeliveryResponseDTO;
import com.abax.delivery.entity.Delivery;
import com.abax.delivery.entity.DeliveryStatus;
import com.abax.delivery.mapper.DeliveryMapper;
import com.abax.delivery.repository.DeliveryRepository;
import com.abax.delivery.websocket.DeliveryEventPublisher;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class DeliveryServiceImpl implements DeliveryService {
    private final DeliveryRepository deliveryRepository;

    private final DeliveryEventPublisher deliveryEventPublisher;
    @Override
    public DeliveryResponseDTO claimDelivery(String deliveryId, ClaimDeliveryRequestDTO request) {

        Delivery delivery = deliveryRepository.findById(deliveryId)
                .orElseThrow(() -> new RuntimeException("Delivery no encontrado"));

        if (delivery.getDriverId() != null) {
            throw new RuntimeException("Este pedido ya fue tomado por otro domiciliario");
        }

        delivery.setDriverId(request.getDriverId());
        delivery.setStatus(DeliveryStatus.ASSIGNED);
        delivery.setAssignedAt(LocalDateTime.now());

        Delivery saved = deliveryRepository.save(delivery);

        DeliveryResponseDTO event = DeliveryMapper.toDTO(saved);

        deliveryEventPublisher.publishDeliveryTaken(event);

        return DeliveryMapper.toDTO(saved);
    }

    @Override
    public List<AvailableDeliveryResponse> getAvailableDeliveries() {

        List<Delivery> deliveries =
                deliveryRepository.findByStatusAndDriverIdIsNull(DeliveryStatus.AVAILABLE);

        return deliveries.stream()
                .map(delivery -> new AvailableDeliveryResponse(
                        delivery.getId(),
                        delivery.getOrderId(),
                        delivery.getStatus(),
                        delivery.getCreatedAt()
                ))
                .toList();
    }

    @Override
    public void pickupDelivery(String deliveryId) {

        Delivery delivery = deliveryRepository.findById(deliveryId)
                .orElseThrow(() -> new RuntimeException("Delivery not found"));

        if (delivery.getStatus() != DeliveryStatus.ASSIGNED) {
            throw new RuntimeException("Delivery is not assigned");
        }

        delivery.setStatus(DeliveryStatus.PICKED_UP);
        delivery.setPickedAt(LocalDateTime.now());

        deliveryRepository.save(delivery);
    }
    @Override
    public void completeDelivery(String deliveryId) {

        Delivery delivery = deliveryRepository.findById(deliveryId)
                .orElseThrow(() -> new RuntimeException("Delivery not found"));

        if (delivery.getStatus() != DeliveryStatus.PICKED_UP) {
            throw new RuntimeException("Delivery is not assigned");
        }

        delivery.setStatus(DeliveryStatus.DELIVERED);
        delivery.setDeliveredAt(LocalDateTime.now());

        deliveryRepository.save(delivery);
    }

    @Override
    public void cancelDelivery(String deliveryId) {

        Delivery delivery = deliveryRepository.findById(deliveryId)
                .orElseThrow(() -> new RuntimeException("Delivery not found"));

        if (delivery.getStatus() == DeliveryStatus.DELIVERED) {
            throw new RuntimeException("Delivered delivery cannot be cancelled");
        }

        if (delivery.getStatus() == DeliveryStatus.PICKED_UP) {
            throw new RuntimeException("Picked up delivery cannot be cancelled");
        }

        if (delivery.getStatus() == DeliveryStatus.CANCELLED) {
            throw new RuntimeException("Delivery already cancelled");
        }

        delivery.setStatus(DeliveryStatus.CANCELLED);
        delivery.setCancelledAt(LocalDateTime.now());

        deliveryRepository.save(delivery);
    }
}
