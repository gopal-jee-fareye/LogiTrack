package com.example.LogiTrack3.service;

import com.example.LogiTrack3.entity.Driver;
import com.example.LogiTrack3.entity.Shipment;
import com.example.LogiTrack3.entity.ShipmentStatus;
import com.example.LogiTrack3.exception.InvalidInputException;
import com.example.LogiTrack3.exception.ResourceNotFoundException;
import com.example.LogiTrack3.repository.DriverRepository;
import com.example.LogiTrack3.repository.ShipmentRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.regex.Pattern;

@Service
public class ShipmentServiceImpl implements ShipmentService {

    private final ShipmentRepository shipmentRepository;
    private final DriverRepository driverRepository;

    private static final String TRACKING_REGEX = "^GJ-\\d+$";

    public ShipmentServiceImpl(ShipmentRepository shipmentRepository,
                               DriverRepository driverRepository) {
        this.shipmentRepository = shipmentRepository;
        this.driverRepository = driverRepository;
    }

    @Override
    public List<Shipment> getAllShipments() {
        return shipmentRepository.findAll();
    }

    @Override
    public Shipment getByTrackingNo(String no) {
        return shipmentRepository.findByTrackingNo(no)
                .orElseThrow(() -> new ResourceNotFoundException("Shipment " + no + " not found"));
    }

    @Override
    public Shipment getById(Long id) {
        if (id < 0) {
            throw new InvalidInputException("ID cannot be negative");
        }
        return shipmentRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Shipment ID " + id + " not found"));
    }

    @Override
    public List<Shipment> createMultiple(List<Shipment> shipments) {
        return shipmentRepository.saveAll(shipments);
    }

    @Override
    public Shipment createValidated(Shipment shipment) {

        if (shipment.getTrackingNo() != null) {

            if (!Pattern.matches(TRACKING_REGEX, shipment.getTrackingNo())) {
                throw new InvalidInputException("Tracking format must be GJ-XXXX");
            }

            if (shipmentRepository.findByTrackingNo(shipment.getTrackingNo()).isPresent()) {
                throw new InvalidInputException("Tracking number already exists");
            }
        }

        shipment.setStatus(ShipmentStatus.PENDING);
        return shipmentRepository.save(shipment);
    }

    @Override
    public Shipment updateShipment(Long id, Shipment details) {
        Shipment existing = getById(id);
        existing.setDeliveryAddress(details.getDeliveryAddress());
        existing.setStatus(details.getStatus());
        return shipmentRepository.save(existing);
    }

    @Override
    public void deleteShipment(Long id) {
        if (!shipmentRepository.existsById(id)) {
            throw new ResourceNotFoundException("Shipment not found");
        }
        shipmentRepository.deleteById(id);
    }

    @Override
    public Shipment assignDriver(Long shipmentId, Long driverId) {
        Shipment shipment = getById(shipmentId);

        Driver driver = driverRepository.findById(driverId)
                .orElseThrow(() -> new ResourceNotFoundException("Driver not found"));

        shipment.setDriver(driver);
        return shipmentRepository.save(shipment);
    }

    @Override
    public List<Shipment> getShipmentsByStatus(ShipmentStatus status) {
        return shipmentRepository.findByStatus(status);
    }

    @Override
    public List<Shipment> getShipmentsByDriverId(Long driverId) {
        return shipmentRepository.findByDriverId(driverId);
    }

    @Override
    public Shipment updateStatus(Long id, ShipmentStatus newStatus) {
        Shipment shipment = getById(id);

        if (shipment.getStatus() == ShipmentStatus.CANCELLED) {
            throw new InvalidInputException("Cancelled shipment cannot be updated");
        }

        shipment.setStatus(newStatus);
        return shipmentRepository.save(shipment);
    }

    @Override
    public Shipment saveShipment(Shipment shipment) {
        // 1. Force a default status if empty to prevent database null errors
        if (shipment.getStatus() == null) {
            shipment.setStatus(ShipmentStatus.PENDING);
        }
        // 2. Actually save and return the result
        return shipmentRepository.save(shipment);
    }
}
