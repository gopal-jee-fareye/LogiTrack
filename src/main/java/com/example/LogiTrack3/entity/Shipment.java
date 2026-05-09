package com.example.LogiTrack3.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.util.Random;

@Getter
@Setter
@Entity
@Table(name = "shipments")
public class Shipment {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(unique = true)
    private String trackingNo;

    private String deliveryAddress;

    @Enumerated(EnumType.STRING)
    private ShipmentStatus status;

    // Many Shipments -> One Driver
    @ManyToOne
    @JoinColumn(name = "driver_id")
    private Driver driver;

    public Shipment() {}

    @PrePersist
    public void generateTrackingNumber() {
        if (this.trackingNo == null || this.trackingNo.isEmpty()) {
            int number = 1000 + new Random().nextInt(9000);
            this.trackingNo = "GJ-" + number;
        }
    }
}
