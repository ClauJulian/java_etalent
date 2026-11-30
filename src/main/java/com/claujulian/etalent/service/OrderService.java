package com.claujulian.etalent.service;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.claujulian.etalent.dto.ItemOrderRequest;
import com.claujulian.etalent.dto.OrderLineResponse;
import com.claujulian.etalent.dto.OrderRequest;
import com.claujulian.etalent.dto.OrderResponse;
import com.claujulian.etalent.exception.InsufficientStockException;
import com.claujulian.etalent.exception.OrderNotFoundException;
import com.claujulian.etalent.model.Order;
import com.claujulian.etalent.model.OrderLine;
import com.claujulian.etalent.model.Product;
import com.claujulian.etalent.repository.OrderLineRepository;
import com.claujulian.etalent.repository.OrderRepository;

@Service 
public class OrderService {
    private final OrderRepository orderRepository;
    private final OrderLineRepository orderLineRepository;
    private final ProductService productService;

    public OrderService(OrderRepository orderRepository,OrderLineRepository orderLineRepository,
        ProductService productService) {
        this.orderRepository = orderRepository;
        this.orderLineRepository = orderLineRepository;
        this.productService = productService;
        }

   
    public OrderResponse saveOrder(OrderRequest request) {
        if (request.getItems() == null || request.getItems().isEmpty()) {
            throw new IllegalArgumentException("El order debe tener al menos un producto.");
        }

        List<Product> products = new ArrayList<>();
        List<Integer> ids = new ArrayList<>();
        BigDecimal total = BigDecimal.ZERO;

        for (ItemOrderRequest item : request.getItems()) {
            if (item.getQuantity() <= 0) {
                throw new IllegalArgumentException("La cantidad debe ser mayor a cero.");
            }
            if (ids.contains(item.getProductId())) {
                throw new IllegalArgumentException(
                        "El producto " + item.getProductId() + " ya está en el order.");
            }
            ids.add(item.getProductId());


            Product p = productService.getProductById(item.getProductId());

            if (p.getStock() < item.getQuantity()) {
                throw new InsufficientStockException("Stock insuficiente para el producto: " + p.getName()
                        );
            }
            p.setStock(p.getStock()-item.getQuantity());

            products.add(p);
            
            total = total.add(p.getPrice().multiply(BigDecimal.valueOf(item.getQuantity())));
        }


        Order order = new Order();
        order.setId(0);
        order.setDate(LocalDateTime.now());
        order.setTotal(total);
        order = orderRepository.save(order);

        List<OrderLine> lines = new ArrayList<>();
        for (int i = 0; i < products.size(); i++) {
            Product p = products.get(i);
            int quantity = request.getItems().get(i).getQuantity();

            OrderLine line = new OrderLine();
            line.setProduct(p);
            line.setQuantity(quantity);
            line.setPrice(p.getPrice());
            line.setOrder(order);
            lines.add(orderLineRepository.save(line));

            productService.updateStock(p, quantity);
        }

        return createResponse(order, lines);
    }

    public List<OrderResponse> ordersAll() {
        List<OrderResponse> respuest = new ArrayList<>();
        for (Order order : orderRepository.findAll()) {
            List<OrderLine> lines = orderLineRepository.findByOrderId(order.getId());
            respuest.add(createResponse(order, lines));
        }
        return respuest;
    }


    public OrderResponse orderById(int id) {
        Optional<Order> result = orderRepository.findById(id);
        if (result.isEmpty()) {
            throw new OrderNotFoundException("No se encontro un pedido con el id " + id);
        }
        Order order = result.get();
        return createResponse(order, orderLineRepository.findByOrderId(id));
    }

    
    private OrderResponse createResponse(Order order, List<OrderLine> lines) {
        List<OrderLineResponse> data = new ArrayList<>();
        for (OrderLine l : lines) {
            BigDecimal subtotal = l.getPrice().multiply(BigDecimal.valueOf(l.getQuantity()));
            data.add(new OrderLineResponse(
                    l.getProduct().getId(),
                    l.getProduct().getName(),
                    l.getQuantity(),
                    l.getPrice(),
                    subtotal));
        }
        return new OrderResponse(order.getId(), order.getDate(), order.getTotal(), data);
    }
}
