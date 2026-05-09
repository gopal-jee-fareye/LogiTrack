package com.example.LogiTrack3.service;

import com.example.LogiTrack3.entity.Shipment;
import com.example.LogiTrack3.entity.ShipmentStatus;

import java.util.List;

public interface ShipmentService {

    List<Shipment> getAllShipments();

    Shipment getByTrackingNo(String no);

    Shipment getById(Long id);

    List<Shipment> createMultiple(List<Shipment> shipments);

    Shipment createValidated(Shipment shipment);

    Shipment updateShipment(Long id, Shipment details);

    void deleteShipment(Long id);

    Shipment assignDriver(Long shipmentId, Long driverId);



    List<Shipment> getShipmentsByDriverId(Long driverId);

    List<Shipment> getShipmentsByStatus(ShipmentStatus status);
    Shipment updateStatus(Long id, ShipmentStatus status);


    Shipment saveShipment(Shipment shipment);
}
