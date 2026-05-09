package com.example.LogiTrack3.controller;

import com.example.LogiTrack3.entity.Shipment;
import com.example.LogiTrack3.repository.ShipmentRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/admin")
@CrossOrigin(origins = "http://localhost:5173")
public class AdminController {

    private final ShipmentRepository shipmentRepository;

    public AdminController(ShipmentRepository shipmentRepository) {
        this.shipmentRepository = shipmentRepository;
    }

    // 🔹 Admin Dashboard
    @GetMapping("/dashboard")
    public String adminDashboard() {
        return "Hello Admin";
    }

    // 🔹 Get All Shipments (LIKE YESTERDAY)
    @GetMapping("/shipments")
    public List<Shipment> getAllShipments() {
        return shipmentRepository.findAll();
    }
}
