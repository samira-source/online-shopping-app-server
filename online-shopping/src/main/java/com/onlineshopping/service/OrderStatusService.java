package com.onlineshopping.service;

import com.onlineshopping.model.OrderStatus;
import com.onlineshopping.repository.OrderStatusRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class OrderStatusService {

    private final OrderStatusRepository orderStatusRepository;

    public OrderStatusService(OrderStatusRepository orderStatusRepository) {
        this.orderStatusRepository = orderStatusRepository;
    }

    // Get all statuses
    public List<OrderStatus> getAllStatuses() {
        return orderStatusRepository.findAll();
    }

    // Get status by ID
    public Optional<OrderStatus> getStatusById(Long id) {
        return orderStatusRepository.findById(id);
    }

    // Create or update status
    public OrderStatus saveStatus(OrderStatus status) {
        return orderStatusRepository.save(status);
    }

    // Delete status by ID
    public void deleteStatus(Long id) {
        orderStatusRepository.deleteById(id);
    }
}
