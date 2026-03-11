package com.abax.delivery.dto.response;

import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;


@AllArgsConstructor
@NoArgsConstructor
@Data
@Getter
@Setter
public class DriverLocationResponse {
    private String driverId;

    private String deliveryId;
    private BigDecimal latitude;
    private BigDecimal longitude;
    private LocalDateTime createdAt;

}
