package com.onlineshopping.controller;

import com.onlineshopping.model.OrderManagement;
import com.onlineshopping.repository.OrderManagementRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/orders")
@CrossOrigin(origins = "http://localhost:3000")
public class OrderManagementController {

    @Autowired
    private OrderManagementRepository orderManagementRepository;

    // ✅ GET all orders
    @GetMapping
    public List<OrderManagement> getAllOrders() {
        return orderManagementRepository.findAll();
    }

    // ✅ GET single order by ID
    @GetMapping("/{id}")
    public ResponseEntity<OrderManagement> getOrderById(@PathVariable Long id) {
        return orderManagementRepository.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // ✅ CREATE new order
    @PostMapping
    public OrderManagement createOrder(@RequestBody OrderManagement order) {
        order.calculateTotalCost();
        return orderManagementRepository.save(order);
    }

    // ✅ UPDATE order
    @PutMapping("/{id}")
    public ResponseEntity<OrderManagement> updateOrder(@PathVariable Long id, @RequestBody OrderManagement updatedOrder) {
        return orderManagementRepository.findById(id)
                .map(order -> {
                    order.setUser(updatedOrder.getUser());
                    order.setAddress_id(updatedOrder.getAddress_id());
                    order.setPayment_id(updatedOrder.getPayment_id());
                    order.setUnit_price(updatedOrder.getUnit_price());
                    order.setNumber_of_items(updatedOrder.getNumber_of_items());
                    order.setOffer(updatedOrder.getOffer());
                    order.setDelivery_cost(updatedOrder.getDelivery_cost());
                    order.setDelivery_date(updatedOrder.getDelivery_date());
                    order.setOrder_date(updatedOrder.getOrder_date());
                    order.setStatus_id(updatedOrder.getStatus_id());

                    // ✅ backend handles total cost logic
                    order.calculateTotalCost();

                    OrderManagement savedOrder = orderManagementRepository.save(order);
                    return ResponseEntity.ok(savedOrder);
                })
                .orElse(ResponseEntity.notFound().build());
    }

    // ✅ DELETE order
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteOrder(@PathVariable Long id) {
        return orderManagementRepository.findById(id)
                .map(order -> {
                    orderManagementRepository.delete(order);
                    return ResponseEntity.ok().<Void>build();
                })
                .orElse(ResponseEntity.notFound().build());
    }
}


