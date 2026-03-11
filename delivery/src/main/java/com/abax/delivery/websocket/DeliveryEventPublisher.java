package com.abax.delivery.websocket;

import com.abax.delivery.dto.response.DeliveryResponseDTO;
import com.abax.delivery.dto.response.DriverLocationResponse;
import com.abax.delivery.websocket.events.DeliveryAvailableEvent;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.stereotype.Service;

@Service
public class DeliveryEventPublisher {

    private final SimpMessagingTemplate messagingTemplate;

    public DeliveryEventPublisher(SimpMessagingTemplate messagingTemplate) {
        this.messagingTemplate = messagingTemplate;
    }

    public void publishDeliveryAvailable(DeliveryAvailableEvent event) {

        messagingTemplate.convertAndSend(
                "/topic/deliveries/available",
                event
        );
    }

    public void publishDeliveryTaken(DeliveryResponseDTO response){

        messagingTemplate.convertAndSend(
                "/topic/deliveries/taken",
                response
        );
    }

    public void publishDriverLocation(DriverLocationResponse event){

        System.out.println("RESPONSE DESDE EVENTOS");
        System.out.println(event);

        messagingTemplate.convertAndSend(
                "/topic/delivery/" + event.getDeliveryId() + "/tracking",
                event
        );
    }
}