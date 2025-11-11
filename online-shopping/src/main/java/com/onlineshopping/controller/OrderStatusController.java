package com.onlineshopping.controller;

import com.onlineshopping.model.OrderStatus;
import com.onlineshopping.service.OrderStatusService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/orderstatus")
@CrossOrigin(origins = "http://localhost:3000")
public class OrderStatusController {

    private final OrderStatusService orderStatusService;

    public OrderStatusController(OrderStatusService orderStatusService) {
        this.orderStatusService = orderStatusService;
    }

    // CREATE new status
    @PostMapping
    public OrderStatus createStatus(@RequestBody OrderStatus status) {
        return orderStatusService.saveStatus(status);
    }

    // READ all statuses
    @GetMapping
    public List<OrderStatus> getAllStatuses() {
        return orderStatusService.getAllStatuses();
    }

    // READ by id
    @GetMapping("/{id}")
    public ResponseEntity<OrderStatus> getStatusById(@PathVariable Long id) {
        return orderStatusService.getStatusById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // UPDATE status
    @PutMapping("/{id}")
    public ResponseEntity<OrderStatus> updateStatus(@PathVariable Long id, @RequestBody OrderStatus statusDetails) {
        return orderStatusService.getStatusById(id).map(status -> {
            status.setStatus(statusDetails.getStatus());
            OrderStatus updatedStatus = orderStatusService.saveStatus(status);
            return ResponseEntity.ok(updatedStatus);
        }).orElse(ResponseEntity.notFound().build());
    }

    // DELETE status
    @DeleteMapping("/{id}")
    public ResponseEntity<Object> deleteStatus(@PathVariable Long id) {
        return orderStatusService.getStatusById(id).map(status -> {
            orderStatusService.deleteStatus(id);
            return ResponseEntity.noContent().build();
        }).orElse(ResponseEntity.notFound().build());
    }
}

