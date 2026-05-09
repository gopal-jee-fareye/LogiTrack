package com.example.LogiTrack3.controller;

import com.example.LogiTrack3.entity.Driver;
import com.example.LogiTrack3.entity.Shipment;
import com.example.LogiTrack3.repository.DriverRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/drivers")   // KEEP PLURAL
@CrossOrigin(origins = "http://localhost:5173")
public class DriverController {

    private final DriverRepository driverRepository;

    public DriverController(DriverRepository driverRepository) {
        this.driverRepository = driverRepository;
    }

    //  Logged-in driver's shipments
    @GetMapping("/shipments")
    public List<Shipment> getMyShipments(Authentication authentication) {

        String username = authentication.getName();

        Driver driver = driverRepository
                .findByUserUsername(username)
                .orElseThrow(() -> new RuntimeException("Driver not found"));

        return driver.getShipments();
    }

    // Dashboard
    @GetMapping("/dashboard")
    public String driverDashboard() {
        return "Welcome Driver!";
    }

    @GetMapping("/all")
    @PreAuthorize("hasRole('ADMIN')") // Only Admin can see the full list
    public List<Driver> getAllDrivers() {
        return driverRepository.findAll();
    }

    // Inside DriverController.java
    @PostMapping
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<Driver> addDriver(@RequestBody Driver driver) {
        try {
            if (driver.getStatus() == null) driver.setStatus("AVAILABLE");
            // Save the new driver including email and phone
            Driver saved = driverRepository.save(driver);
            return ResponseEntity.ok(saved);
        } catch (Exception e) {
            return ResponseEntity.status(400).body(null);
        }
    }

    // Inside DriverController.java

    // 1. Delete Driver (Admin Only)
    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<?> deleteDriver(@PathVariable Long id) {
        driverRepository.deleteById(id);
        return ResponseEntity.ok("Driver removed from fleet");
    }

    // 2. Edit/Update Driver (Admin Only)
    @PutMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<Driver> updateDriver(@PathVariable Long id, @RequestBody Driver details) {
        Driver existing = driverRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Driver not found"));

        existing.setName(details.getName());
        existing.setEmail(details.getEmail());
        existing.setPhone(details.getPhone());
        existing.setLicenseNumber(details.getLicenseNumber());
        existing.setDriverCode(details.getDriverCode());

        return ResponseEntity.ok(driverRepository.save(existing));
    }

}
