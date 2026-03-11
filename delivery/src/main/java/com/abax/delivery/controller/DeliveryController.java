package com.abax.delivery.controller;

import com.abax.delivery.dto.request.ClaimDeliveryRequestDTO;
import com.abax.delivery.dto.response.AvailableDeliveryResponse;
import com.abax.delivery.dto.response.DeliveryResponseDTO;
import com.abax.delivery.service.DeliveryService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/deliveries")
@RequiredArgsConstructor
public class DeliveryController {

    private final DeliveryService deliveryService;
    @PostMapping("/{deliveryId}/claim")
    public DeliveryResponseDTO claimDelivery(
            @PathVariable String deliveryId,
            @RequestBody ClaimDeliveryRequestDTO request) {

        return deliveryService.claimDelivery(deliveryId, request);
    }

    @PostMapping("/{deliveryId}/pickup")
    public ResponseEntity<Void> pickupDelivery(@PathVariable String deliveryId) {
        deliveryService.pickupDelivery(deliveryId);
        return ResponseEntity.ok().build();
    }

    @PostMapping("/{deliveryId}/complete")
    public ResponseEntity<Void> completeDelivery(@PathVariable String deliveryId) {
        deliveryService.completeDelivery(deliveryId);
        return ResponseEntity.ok().build();
    }

    @PostMapping("/{deliveryId}/cancel")
    public ResponseEntity<Void> cancelDelivery(@PathVariable String deliveryId) {
        deliveryService.cancelDelivery(deliveryId);
        return ResponseEntity.ok().build();
    }

    @GetMapping("/available")
    public ResponseEntity<List<AvailableDeliveryResponse>> getAvailableDeliveries() {
        return ResponseEntity.ok(deliveryService.getAvailableDeliveries());
    }


}
