package com.claujulian.etalent.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.claujulian.etalent.model.OrderLine;

public interface OrderLineRepository extends JpaRepository<OrderLine,Integer>{
 
    List<OrderLine> findByOrderId(int orderId);

    boolean existsByProductId(int productId);
}
