package com.abax.delivery.entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;
import java.util.List;

@Entity
@Table(name = "drivers")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Driver {

    @Id
    private String id;

    private String name;

    private String phone;

    @Column(name = "vehicle_type")
    private String vehicleType;

    private String status;

    @Column(name = "created_at")
    private LocalDateTime createdAt;

}
