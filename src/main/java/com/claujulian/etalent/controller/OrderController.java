package com.claujulian.etalent.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.claujulian.etalent.dto.OrderRequest;
import com.claujulian.etalent.dto.OrderResponse;
import com.claujulian.etalent.service.OrderService;

@RestController 
@RequestMapping("/orders") 
public class OrderController {
    private final OrderService orderService;
    public OrderController(OrderService orderService) {
        this.orderService = orderService;
    }

    @PostMapping
    public ResponseEntity<OrderResponse> createOrder(@RequestBody OrderRequest request) {
        OrderResponse nuevo = orderService.saveOrder(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(nuevo); // 201
    }

    @GetMapping
    public ResponseEntity<List<OrderResponse>> listOrder() {
        return ResponseEntity.ok(orderService.ordersAll()); // 200
    }

    // GET /pedidos/{id} -> un pedido. Si no existe, 404 (GlobalExceptionHandler).
    @GetMapping("/{id}")
    public ResponseEntity<OrderResponse> orderById(@PathVariable int id) {
        return ResponseEntity.ok(orderService.orderById(id)); // 200
    }
}
