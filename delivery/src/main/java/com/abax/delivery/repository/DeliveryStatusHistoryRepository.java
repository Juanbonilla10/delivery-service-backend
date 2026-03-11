package com.abax.delivery.repository;


import com.abax.delivery.entity.DeliveryStatusHistory;
import org.springframework.data.jpa.repository.JpaRepository;



public interface DeliveryStatusHistoryRepository extends JpaRepository<DeliveryStatusHistory, String> {


}