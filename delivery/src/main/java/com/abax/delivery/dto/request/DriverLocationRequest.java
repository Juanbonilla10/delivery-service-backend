package com.abax.delivery.dto.request;


import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;

@Getter
@Setter
public class DriverLocationRequest {

    private String driverId;
    private BigDecimal latitude;
    private BigDecimal longitude;

    // getters y setters
}
