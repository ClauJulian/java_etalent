package com.claujulian.etalent.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.claujulian.etalent.model.Order;

public interface OrderRepository extends JpaRepository<Order, Integer> {

    
} 
