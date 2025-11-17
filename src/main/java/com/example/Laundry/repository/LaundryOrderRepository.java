package com.example.Laundry.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.Laundry.model.LaundryOrder;

public interface LaundryOrderRepository extends JpaRepository<LaundryOrder, Long> {
}
