package com.abax.delivery.entity;


import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
@Entity
@Table(name = "orders")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Order {

    @Id
    private String id;

    @Column(name = "external_order_id")
    private String externalOrderId;

    @Column(name = "customer_name")
    private String customerName;

    private String phone;

    private String address;

    private BigDecimal latitude;

    private BigDecimal longitude;

    private BigDecimal total;

    private String notes;

    @Column(name = "created_at")
    private LocalDateTime createdAt;

    @OneToMany(mappedBy = "order", cascade = CascadeType.ALL)
    private List<OrderItem> items;

}
