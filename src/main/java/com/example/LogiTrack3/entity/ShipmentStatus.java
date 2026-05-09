package com.example.LogiTrack3.entity;

public enum ShipmentStatus {
    PENDING,
    READY,      // ⬅️ Add this
    ASSIGNED,
    IN_TRANSIT,
    DELIVERED,
    CANCELLED
}