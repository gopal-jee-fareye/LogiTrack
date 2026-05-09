package com.example.LogiTrack3.repository;

import com.example.LogiTrack3.entity.Shipment;
import com.example.LogiTrack3.entity.ShipmentStatus;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface ShipmentRepository extends JpaRepository<Shipment, Long> {

    Optional<Shipment> findByTrackingNo(String trackingNo);

    List<Shipment> findByStatus(ShipmentStatus status);

    List<Shipment> findByDriverId(Long driverId);

}
