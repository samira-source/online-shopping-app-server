package com.onlineshopping.service;

import com.onlineshopping.model.OrderManagement;
import com.onlineshopping.repository.OrderManagementRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class OrderManagementService {

    private final OrderManagementRepository orderRepository;

    public OrderManagementService(OrderManagementRepository orderRepository) {
        this.orderRepository = orderRepository;
    }

    public List<OrderManagement> getAllOrders() {
        return orderRepository.findAll();
    }

    public Optional<OrderManagement> getOrderById(Long id) {
        return orderRepository.findById(id);
    }

    public OrderManagement saveOrder(OrderManagement order) {
        return orderRepository.save(order);
    }

    public void deleteOrder(Long id) {
        orderRepository.deleteById(id);
    }
}


