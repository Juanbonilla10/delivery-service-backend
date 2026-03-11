package com.abax.delivery.entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "delivery_status_history")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class DeliveryStatusHistory {

    @Id
    private String id;

    @ManyToOne
    @JoinColumn(name = "delivery_id")
    private Delivery delivery;

    private String status;

    @Column(name = "created_at")
    private LocalDateTime createdAt;

}
