package com.example.LogiTrack3.controller;

import com.example.LogiTrack3.entity.Shipment;
import com.example.LogiTrack3.entity.ShipmentStatus;
import com.example.LogiTrack3.service.ShipmentService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/shipments")
@RequiredArgsConstructor
@CrossOrigin(origins = "http://localhost:5173")
public class ShipmentController {

    private final ShipmentService shipmentService;

    // 🔗 1. Get All Shipments
    @GetMapping
    public List<Shipment> getAllShipments() {
        return shipmentService.getAllShipments();
    }

    // 🔗 2. Get Single Shipment by ID
    @GetMapping("/{id}")
    public Shipment getById(@PathVariable Long id) {
        return shipmentService.getById(id);
    }

    // 🔗 3. Tracking Search (Public or Private)
    @GetMapping("/tracking/{trackingNo}")
    public Shipment getByTrackingNo(@PathVariable String trackingNo) {
        return shipmentService.getByTrackingNo(trackingNo);
    }

    // 🔗 4. Create New Shipment
    @PostMapping("/validate")
    public ResponseEntity<?> createShipment(@RequestBody Shipment shipment) {
        try {
            Shipment saved = shipmentService.saveShipment(shipment);
            return ResponseEntity.ok(saved);
        } catch (Exception e) {
            return ResponseEntity.status(400).body("Error: " + e.getMessage());
        }
    }

    // 🔗 5. Assign Driver to Shipment (Admin Only)
    @PutMapping("/{id}/assign/{driverId}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<?> assignDriver(@PathVariable Long id, @PathVariable Long driverId) {
        try {
            Shipment updated = shipmentService.assignDriver(id, driverId);
            return ResponseEntity.ok(updated);
        } catch (Exception e) {
            return ResponseEntity.status(400).body("Error: " + e.getMessage());
        }
    }

    // 🔗 6. Update Status (Used by Drivers or Admins)
    @PutMapping("/{id}/status")
    public ResponseEntity<?> updateStatus(@PathVariable Long id, @RequestParam ShipmentStatus status) {
        try {
            Shipment updated = shipmentService.updateStatus(id, status);
            return ResponseEntity.ok(updated);
        } catch (Exception e) {
            return ResponseEntity.status(400).body("Error: " + e.getMessage());
        }
    }

    // 🔗 7. Delete Shipment (Admin Only)
    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<?> deleteShipment(@PathVariable Long id) {
        try {
            shipmentService.deleteShipment(id);
            return ResponseEntity.ok("Shipment deleted successfully");
        } catch (Exception e) {
            return ResponseEntity.status(404).body("Shipment not found");
        }
    }
}