package com.abax.delivery.repository;

import com.abax.delivery.entity.Delivery;
import com.abax.delivery.entity.DeliveryStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;
import java.util.Optional;

public interface DeliveryRepository extends JpaRepository<Delivery, String> {

    List<Delivery> findByStatusAndDriverIdIsNull(DeliveryStatus status);

    @Query("""
    SELECT d
    FROM Delivery d
    WHERE d.driverId = :driverId
    AND d.status IN ('ASSIGNED','PICKED_UP')
    """)
    List<Delivery> findActiveDeliveryByDriver(String driverId);

}