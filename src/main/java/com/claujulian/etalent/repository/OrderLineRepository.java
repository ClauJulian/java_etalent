package com.claujulian.etalent.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.claujulian.etalent.model.OrderLine;

public interface OrderLineRepository extends JpaRepository<OrderLine,Integer>{

}
