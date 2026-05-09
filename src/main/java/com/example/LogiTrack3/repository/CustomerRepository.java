package com.example.LogiTrack3.repository;

import com.example.LogiTrack3.entity.Customer;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CustomerRepository extends JpaRepository<Customer, Long> {
}
