package com.abax.delivery.repository;

import com.abax.delivery.entity.Delivery;
import com.abax.delivery.entity.DeliveryStatus;
import com.abax.delivery.entity.DriverLocation;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface DriverLocationRepository extends JpaRepository<DriverLocation, String> {

}